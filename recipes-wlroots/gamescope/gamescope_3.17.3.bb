SUMMARY = "gamescope: the micro-compositor formerly known as steamcompmgr"
HOMEPAGE = "https://github.com/ValveSoftware/gamescope"
LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=a0fe8e93fee55f3a3a8cc0681c48448a"

REQUIRED_DISTRO_FEATURES = "x11 wayland"

DEPENDS += " \
	aom \
	catch2 \
	cmake-native \
	glm \
	glslang-native \
	hwdata \
	libei \
	libdecor \
	libdisplay-info \
	libdrm \
	libinput \
	libx11\
	libxcomposite \
	libxcursor \
	libxkbcommon \
	libxres \
	libxmu \
	libxrender \
	libxtst \
	libxxf86vm \
	libxfixes \
	libxext \
	libxdamage \
	luajit \
	seatd \
	stb \
	vulkan-loader \
	vulkan-headers \
	wayland \
	wayland-native \
	wayland-protocols \
	xcb-util-wm \
	xwayland \
"

RDEPENDS:${PN} = "xwayland hwdata"

CXXFLAGS:append = " -I${STAGING_INCDIR}/stb"

PACKAGECONFIG ?= "${@bb.utils.filter('DISTRO_FEATURES', 'pipewire', d)} sdl2_backend rt_cap avif_screenshots openvr input_emulation drm_backend"
PACKAGECONFIG[benchmark] = "-Dbenchmark=enabled,-Dbenchmark=disabled"
PACKAGECONFIG[input_emulation] = "-Dinput_emulation=enabled,-Dinput_emulation=disabled,libei"
PACKAGECONFIG[openvr] = "-Denable_openvr_support=true,-Denable_openvr_support=false"
PACKAGECONFIG[pipewire] = "-Dpipewire=enabled,-Dpipewire=disabled,pipewire"
PACKAGECONFIG[avif_screenshots] = "-Davif_screenshots=enabled,-Davif_screenshots=disabled,libavif"
PACKAGECONFIG[rt_cap] = "-Drt_cap=enabled,-Drt_cap=disabled,libcap"
PACKAGECONFIG[sdl2_backend] = "-Dsdl2_backend=enabled,-Dsdl2_backend=disabled,virtual/libsdl2"
PACKAGECONFIG[drm_backend] = "-Ddrm_backend=enabled,-Ddrm_backend=disabled"

SRC_URI = "   \
	gitsm://github.com/ValveSoftware/gamescope.git;branch=master;lfs=0;protocol=https \
	file://0001-meson.build-dont-use-wrap-based-subprojects.patch \
	file://0001-meson.build-dont-leak-buildpath.patch \
"
SRCREV = "87b52b06af91aaf5339264a437ea97f070793c7e"


inherit meson pkgconfig features_check

EXTRA_OEMESON += "--buildtype release --cross-file=${WORKDIR}/meson-${PN}.cross"

do_write_config:append() {
    cat >${WORKDIR}/meson-${PN}.cross <<EOF
[binaries]
cmake = '${STAGING_BINDIR_NATIVE}/cmake'
EOF
}


do_install:append() {
	rm -rf ${D}${includedir} ${D}${libdir}/pkgconfig
	rm -f ${D}${libdir}/*.a ${D}${bindir}/di-edid-decode
}

FILES_SOLIBSDEV = ""
FILES:${PN} += "${datadir} ${libdir}"
