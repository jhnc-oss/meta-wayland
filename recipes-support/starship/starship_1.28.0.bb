SUMMARY = "The minimal, blazing-fast, and infinitely customizable prompt for any shell"
HOMEPAGE = "https://github.com/starship/starship"
LICENSE = "ISC"
LIC_FILES_CHKSUM = "file://LICENSE;md5=a25cce5cb436456c4b21461a3ff95b0d"

SRC_URI = "git://github.com/starship/starship.git;protocol=https;nobranch=1;tag=v${PV}"
SRCREV = "ba231256ab937d08262f9081103eae88081d343f"

inherit ptest-cargo cargo-update-recipe-crates

require ${BPN}-crates.inc

do_configure:prepend() {
    sed -i "s|strip\ =\ true|strip\ =\ false|g" ${S}/Cargo.toml
}

RUST_TEST_ARGS = "--skip modules::git_ --skip modules::hg_ --skip modules::fossil_ --skip modules::pijul_ --skip modules::vcs --skip modules::custom::tests::test_render_require_repo_in"

INSANE_SKIP:${PN}-ptest += "buildpaths"
