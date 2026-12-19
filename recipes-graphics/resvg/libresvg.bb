SUMMARY = "resvg is an SVG rendering library"
HOMEPAGE = "https://github.com/linebender/resvg"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE-MIT;md5=23f3330d0ac4521d09ec0366c4e6cc25"

SRC_URI = "git://github.com/linebender/resvg.git;protocol=https;branch=main;tag=v${PV}"
SRCREV = "b923c756ac3fbbbac9d456a1485bdd8158438b7f"
PV = "0.51.0"

inherit cargo_c cargo-update-recipe-crates

require resvg-crates.inc

CARGO_BUILD_FLAGS += "--workspace"
