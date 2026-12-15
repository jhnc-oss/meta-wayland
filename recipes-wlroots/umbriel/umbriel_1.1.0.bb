SUMMARY = "Umbriel is a Wayland compositor designed for daily use"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=228706ef8cc34901ce9ba4809a53433a"

SRC_URI = "git://github.com/noctalia-dev/umbriel.git;protocol=https;branch=main;tag=v${PV}"
SRC_URI += " \
	file://0001-fix-crosscompile.patch \
	file://0002-fix-view-keep-the-anchored-edges-of-a-float-when-the.patch \
"
SRCREV = "612abd99c7713c36c07567bd1126533b5c75dc48"

REQUIRED_DISTRO_FEATURES = "wayland x11"

DEPENDS += " \
	wayland \
	wayland-native \
	wayland-protocols \
	wlroots-0.20 \
	libxkbcommon \
	libinput \
	libei \
	udev \
	pixman \
	nlohmann-json \
	cairo \
	pango \
	libdrm \
	virtual/libgbm \
	virtual/egl \
	virtual/libgles2 \
	libdisplay-info \
	libxcb \
	xcb-util-wm \
	tomlplusplus \
"

inherit meson pkgconfig features_check

PACKAGECONFIG ?= " \
	${@bb.utils.contains('TCLIBC', 'glibc', 'jemalloc', '', d)} \
	lcms2 \
"
PACKAGECONFIG[jemalloc] = "-Djemalloc=enabled,-Djemalloc=disabled,jemalloc"
PACKAGECONFIG[lcms2] = "-Dlcms2=enabled,-Dlcms2=disabled,lcms"

EXTRA_OEMESON += "-Dtests=disabled -Dharness=disabled"

FILES:${PN} += "${datadir} ${systemd_user_unitdir} ${nonarch_libdir}/dinit.d"

RRECOMMENDS:${PN} ?= "xdg-desktop-portal-umbriel"
