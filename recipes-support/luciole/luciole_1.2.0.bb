SUMMARY = "Native Wayland file manager using Noctalia rendering and controls"
HOMEPAGE = "https://github.com/noctalia-dev/luciole"
LICENSE = "MIT"
LIC_FILES_CHKSUM = " \
	file://LICENSE;md5=5bfb80cec167977c091bc9583c7f59c8 \
	file://lib/assets/fonts/tabler-icons-license.txt;md5=ed422355f685d767a7c19898a8afa7d9 \
"

SRC_URI = " \
	git://github.com/noctalia-dev/luciole.git;protocol=https;branch=main;tag=v${PV} \
	file://0001-build-prefix-the-GLib-isystem-path-with-the-cross-sys_root.patch \
	file://0002-sidebar-keep-the-usage-bar-of-a-selected-drive-visible.patch \
"
SRCREV = "0005e9057087d3924fe3b6f061bb8d81057f8e19"

REQUIRED_DISTRO_FEATURES = "wayland opengl"

DEPENDS += " \
	wayland \
	wayland-native \
	wayland-protocols \
	virtual/egl \
	virtual/libgles2 \
	glib-2.0 \
	curl \
	libxml2 \
	gdk-pixbuf \
	librsvg \
	libpng \
	libarchive \
	xz \
	acl \
	freetype \
	fontconfig \
	cairo \
	pango \
	harfbuzz \
	libxkbcommon \
	stb \
	tomlplusplus \
	nlohmann-json \
"

inherit meson pkgconfig features_check mime-xdg bash-completion

EXTRA_OEMESON += " \
	-Dtests=disabled \
	-Dwerror=false \
	-Dbuild_revision=${SRCREV} \
"

FILES:${PN} += " \
	${datadir}/dbus-1 \
	${datadir}/xdg-desktop-portal \
	${datadir}/luciole \
	${datadir}/licenses \
	${datadir}/zsh \
	${datadir}/fish \
	${datadir}/icons \
"

RDEPENDS:${PN} += " \
	gvfs \
	gvfsd-trash \
	shared-mime-info \
	gsettings-desktop-schemas \
	dconf \
"

RRECOMMENDS:${PN} += " \
	glib-networking \
	gvfsd-sftp \
	ffmpeg \
	poppler \
	7zip \
	xdg-terminal-exec \
"
