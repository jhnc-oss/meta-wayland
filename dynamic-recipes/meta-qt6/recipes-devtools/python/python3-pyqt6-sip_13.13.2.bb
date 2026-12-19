SUMMARY = "Runtime support module for PyQt6 bindings"
HOMEPAGE = "https://www.riverbankcomputing.com/software/sip/"
LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=bc996f4e03c98eae60de43496026f863"

PYPI_PACKAGE = "pyqt6_sip"

SRC_URI[sha256sum] = "a71f0dee08c8a89399bb7c1573de04a54a8c72eeef14cc21385b8a3c11976efa"

inherit pypi python_setuptools_build_meta
