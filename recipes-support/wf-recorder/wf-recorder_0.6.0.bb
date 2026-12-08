SUMMARY = "A Wayland Screen Recorder"
HOMEPAGE = "https://github.com/ammen99/wf-recorder"
BUGTRACKER = "https://github.com/ammen99/wf-recorder/issues"
SECTION = "graphics"
LICENSE = "MIT"

LIC_FILES_CHKSUM = "file://${S}/LICENSE;md5=dd7ed145448eb375bc1d98e5169ae84e"

DEPENDS = " \
	wayland \
	wayland-native \
	wayland-protocols \
	ffmpeg \
	pipewire \
"

REQUIRED_DISTRO_FEATURES = "wayland"

SRC_URI = " \
	git://github.com/ammen99/wf-recorder.git;protocol=https;branch=master;tag=v${PV} \
	file://0001-frame-writer-query-supported-formats-with-avcodec_ge.patch \
"
SRCREV = "ca103be2473db0983baf74e17b291385c3c79d79"

inherit meson pkgconfig features_check

EXTRA_OEMESON += "--buildtype release -Dpulse=disabled -Dpipewire=enabled -Ddefault_audio_backend=pipewire"

FILES:${PN} += "${datadir}/fish"

