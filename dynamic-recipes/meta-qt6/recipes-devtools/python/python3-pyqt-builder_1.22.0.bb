SUMMARY = "PEP 517 compliant build system for PyQt and related projects"
HOMEPAGE = "https://github.com/Python-PyQt/PyQt-builder"
LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=236276327275fdb261636fb40b18d88d"

DEPENDS += "python3-setuptools-scm-native"

PYPI_PACKAGE = "pyqt_builder"

SRC_URI[sha256sum] = "7d1ca8bfa4f95460ff13f4e663efa78d35da3737aef67ba5fd051975d3fdb0f4"

inherit pypi python_setuptools_build_meta

RDEPENDS:${PN} += " \
    python3-packaging \
    sip \
"

BBCLASSEXTEND = "native nativesdk"
