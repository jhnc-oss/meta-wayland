DESCRIPTION = "RFC3261 compliant SIP User-Agent library."
HOMEPAGE = "https://github.com/freeswitch/sofia-sip"
SECTION = "libs"

DEPENDS = "glib-2.0 dbus-glib openssl"

LICENSE = "LGPL-2.1-only"
LIC_FILES_CHKSUM = "file://COPYING;md5=03068f550c635f6520e0f0252da412fc"

SRCREV = "32d723dd1877f00ac8fa119b2544a97c460593e2"

SRC_URI = "git://github.com/freeswitch/sofia-sip.git;protocol=https;branch=master;tag=v${PV}"

inherit autotools pkgconfig

EXTRA_OECONF += "--with-glib"

CFLAGS += "-Wno-incompatible-pointer-types"

