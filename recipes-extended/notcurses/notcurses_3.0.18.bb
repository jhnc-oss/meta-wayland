SUMMARY = "Notcurses: blingful TUIs and character graphics"
HOMEPAGE = "https://github.com/dankamongmen/notcurses"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://COPYRIGHT;md5=06d14c3da5550a5031c5ea92c9b15fb6"

inherit cmake pkgconfig

SRC_URI = "git://github.com/dankamongmen/notcurses.git;protocol=https;branch=master;tag=v${PV}"
SRCREV = "9a508f418cd4f45327acb8e2a5fdc4708476f24b"

DEPENDS = "libffi libdeflate gpm zlib libunistring"
DEPENDS += "${@bb.utils.contains('LICENSE_FLAGS_ACCEPTED', 'commercial', 'ffmpeg', '', d)}"

EXTRA_OECMAKE = "-DUSE_DOCTEST=OFF -DUSE_PANDOC=OFF"
