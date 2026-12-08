SUMMARY = "Volume control for PipeWire"
DESCRIPTION = "pwvucontrol controls playback and capture streams, devices, \
ports and card profiles of PipeWire through WirePlumber."
HOMEPAGE = "https://github.com/saivert/pwvucontrol"
BUGTRACKER = "https://github.com/saivert/pwvucontrol/issues"
SECTION = "multimedia"

LICENSE = "GPL-3.0-or-later"
LIC_FILES_CHKSUM = "file://COPYING;md5=8f0e2cd40e05189ec81232da84bd6e1a"

inherit cargo_common cargo-update-recipe-crates meson pkgconfig gettext gsettings gtk-icon-cache features_check

REQUIRED_DISTRO_FEATURES = "pipewire"
ANY_OF_DISTRO_FEATURES = "opengl vulkan"

GTKIC_VERSION = "4"

SRC_URI = " \
    git://github.com/saivert/pwvucontrol.git;protocol=https;nobranch=1;tag=${PV} \
    git://github.com/saivert/wireplumber.rs.git;protocol=https;nobranch=1;name=wireplumber;destsuffix=wireplumber;type=git-dependency \
    git://github.com/saivert/wireplumber.rs.git;protocol=https;nobranch=1;name=wireplumber-sys;destsuffix=wireplumber/sys;subpath=sys;type=git-dependency \
    file://0001-meson-support-cross-compilation-via-a-rust_target-cr.patch \
"
SRCREV = "fd5c9d1e5458b625d45e4159634b5b072f66cde1"
SRCREV_wireplumber = "04fbbc6ea157cdd7061f6a5f2a6b22e102fccbcc"
SRCREV_wireplumber-sys = "04fbbc6ea157cdd7061f6a5f2a6b22e102fccbcc"
SRCREV_FORMAT = "default_wireplumber_wireplumber-sys"

require ${BPN}-crates.inc

DEPENDS = " \
    blueprint-compiler-native \
    clang-native \
    glib-2.0 \
    glib-2.0-native \
    gtk4 \
    hicolor-icon-theme \
    libadwaita \
    pipewire \
    wireplumber \
"

do_write_config:append:class-target() {
	cat > ${WORKDIR}/meson-rust.cross <<-EOF
	[properties]
	rust_target = '${RUST_HOST_SYS}'
	EOF
}

EXTRA_OEMESON:append:class-target = " --cross-file ${WORKDIR}/meson-rust.cross"

do_configure:prepend() {
	cargo_common_do_configure
}

do_compile:prepend() {
	mkdir -p ${B}/cargo-home
	install -m 0644 ${CARGO_HOME}/config.toml ${B}/cargo-home/config.toml
}

export CARGO_NET_OFFLINE = "1"
export CARGO_BUILD_JOBS = "${@oe.utils.cpu_count()}"
export RUSTFLAGS
export LIBCLANG_PATH = "${STAGING_LIBDIR_NATIVE}/libclang.so"
export CLANG_PATH = "${STAGING_BINDIR_NATIVE}/clang"
export BINDGEN_EXTRA_CLANG_ARGS = "${HOST_CC_ARCH} ${TOOLCHAIN_OPTIONS} --target=${TARGET_SYS}"
export GI_TYPELIB_PATH = "${STAGING_LIBDIR}/girepository-1.0/"

FILES:${PN} += "${datadir}/metainfo"
