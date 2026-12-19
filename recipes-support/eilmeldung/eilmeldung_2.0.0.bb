SUMMARY = "eilmeldung is a TUI RSS reader based on the awesome news-flash library"
HOMEPAGE = "https://github.com/christo-auer/eilmeldung"
LICENSE = "GPL-3.0-only"
LIC_FILES_CHKSUM = "file://LICENSE;md5=1ebbd3e34237af26da5dc08a4e440464"

SRC_URI += " git://github.com/christo-auer/eilmeldung.git;protocol=https;nobranch=1;tag=${PV}"
SRCREV = "828ac4dc0cb2c6e7055f029f9b5b6e96d1bbbb82"

DEPENDS = "openssl sqlite3 libxml2 clang-native"

inherit ptest-cargo cargo-update-recipe-crates pkgconfig

require ${BPN}-crates.inc

do_configure:prepend() {
	sed -i "s|strip\ =\ true|strip\ =\ false|g" ${S}/Cargo.toml
}

INSANE_SKIP:${PN}-ptest += "buildpaths"

export OPENSSL_NO_VENDOR = "1"
export AWS_LC_SYS_NO_JITTER_ENTROPY = "1"
export LIBCLANG_PATH = "${STAGING_LIBDIR_NATIVE}/libclang.so"
export BINDGEN_EXTRA_CLANG_ARGS = "${HOST_CC_ARCH} ${TOOLCHAIN_OPTIONS} --target=${TARGET_SYS}"
