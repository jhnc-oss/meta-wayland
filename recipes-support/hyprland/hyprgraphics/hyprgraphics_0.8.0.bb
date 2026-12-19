SUMMARY = "Hyprgraphics is a small C++ library with graphics / resource related utilities used across the hypr* ecosystem"
HOMEPAGE = "https:/github.com/hyprwm/hypgraphics"
LICENSE = "BSD-3-Clause"

LIC_FILES_CHKSUM = "file://LICENSE;md5=778ddc598b3f2a2da3657dda514da983"

DEPENDS = "pixman cairo giflib jpeg hyprutils libdrm libwebp libpng file pango virtual/egl virtual/libgles2"

SRC_URI = "git://github.com/hyprwm/hyprgraphics.git;protocol=https;branch=main;tag=v${PV}"

SRCREV = "6ef287d2e389a0e3ad57e90c1fcfdc7fa26007fe"
inherit cmake pkgconfig


PACKAGECONFIG ?= "heif jxl svg"
PACKAGECONFIG[heif] = ",,libheif"
PACKAGECONFIG[jxl] = ",,libjxl"
PACKAGECONFIG[svg] = ",,librsvg"
