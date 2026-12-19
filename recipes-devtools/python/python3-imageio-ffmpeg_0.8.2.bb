SUMMARY = "FFMPEG wrapper for Python"
LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=4c1d517105fede816785b75e91a3a1e5"

SRC_URI = "git://github.com/imageio/imageio-ffmpeg.git;protocol=https;branch=main;tag=v${PV}"

inherit python_setuptools_build_meta

SRCREV = "06bfcb1c45363066dea2c02ab0dda2999642d5a3"

RDEPENDS:${PN} += "ffmpeg python3-imageio"
