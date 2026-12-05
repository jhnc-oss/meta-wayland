SUMMARY = "A shadowplay-like screen recorder for Linux"
HOMEPAGE = "https://git.dec05eba.com/gpu-screen-recorder"
SECTION = "graphics"
LICENSE = "GPL-3.0-only"

LIC_FILES_CHKSUM = "file://${S}/LICENSE;md5=1ebbd3e34237af26da5dc08a4e440464"

DEPENDS = " \
	wayland \
	wayland-native \
	wayland-protocols \
	ffmpeg \
	pipewire \
	libpulse \
	libx11 \
	xcomposite \
	libdrm \
	libva \
	libcap \
	dbus \
"

REQUIRED_DISTRO_FEATURES = "wayland x11"

SRC_URI = "git://repo.dec05eba.com/gpu-screen-recorder;protocol=https;branch=master;tag=${PV}"
SRCREV = "663efa8d52ec9c4914d521be82f67769a456fdc7"

inherit meson pkgconfig features_check

EXTRA_OEMESON += "--buildtype release"

do_install:append() {
	rm ${D}${systemd_user_unitdir}/${PN}.service
	rm -r ${D}${datadir}/licenses
}

FILES:${PN} += "${libdir}"
