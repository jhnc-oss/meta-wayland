SUMMARY = "A minimal login greeter for greetd that matches the look and feel of Noctalia Shell"
HOMEPAGE = "https://github.com/noctalia-dev/noctalia-greeter"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=74d7ade23297cf06481e647f3c8e20e6"

DEPENDS = " \
	wayland \
	wayland-native \
	wayland-protocols \
	libxkbcommon \
	freetype \
	fontconfig \
	cairo \
	pango \
	librsvg \
	glib-2.0 \
	wlroots-0.20 \
	libinput \
	libjxl \
	libwebp \
	tomlplusplus \
	nlohmann-json \
	stb \
	${@bb.utils.contains('DISTRO_FEATURES', 'wayland', 'virtual/egl virtual/libgles2', 'epoxy', d)} \
"

SRC_URI = "git://github.com/noctalia-dev/noctalia-greeter.git;protocol=https;branch=main;tag=v${PV}"
SRC_URI += "file://0001-assets-buildpath.patch"
SRCREV = "559bb9691e0ead9fecc19a7e6bc3dcb176ee10bf"

inherit meson pkgconfig

FILES:${PN} += " \
	${datadir}/polkit-1/actions/org.noctalia.greeter.apply-appearance.policy \
	${nonarch_libdir}/tmpfiles.d \
"

RDEPENDS:${PN} += "greetd"
