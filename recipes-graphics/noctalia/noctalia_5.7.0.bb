SUMMARY = "A lightweight Wayland shell and bar built directly on Wayland + OpenGL ES, with no Qt or GTK dependency"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=a8a7a1400443d6ac5151a0ac0f432059"

SRC_URI = "git://github.com/noctalia-dev/noctalia.git;protocol=https;branch=main;tag=v${PV}"
SRCREV = "e0a4374110154eda3c0d012f70a4e375f0f33a27"
SRC_URI += " \
	file://0001-wallpaper-use-the-desktop-layer-shell-namespace.patch \
	file://0002-capture-fall-back-to-KWin-s-ScreenShot2-D-Bus-interface.patch \
	file://0003-shell-prefer-the-desktop-entry-icon-over-window-icon.patch \
"

REQUIRED_DISTRO_FEATURES = "opengl pam polkit pipewire"

DEPENDS += " \
	sdbus-c++ \
	wayland \
	wayland-native \
	wayland-protocols \
	freetype \
	cairo \
	fontconfig \
	glib-2.0 \
	pango \
	harfbuzz \
	libjxl \
	librsvg \
	libxkbcommon \
	libxml2 \
	libqalculate \
	libsodium \
	libsecret \
	md4c \
	nlohmann-json \
	polkit \
	pipewire \
	wireplumber \
	libpam \
	curl \
	libwebp \
	stb \
	tomlplusplus \
	${@bb.utils.contains('DISTRO_FEATURES', 'wayland', 'virtual/egl virtual/libgles2', 'epoxy', d)} \
"

inherit meson pkgconfig features_check mime-xdg

PACKAGECONFIG ?= "${@bb.utils.contains('TCLIBC', 'glibc', 'jemalloc', '', d)}"
PACKAGECONFIG[jemalloc] = "-Djemalloc=enabled,-Djemalloc=disabled,jemalloc"

FILES:${PN} += "${datadir}"

RRECOMMENDS:${PN} ?= " \
	app2unit \
	bash \
	bluez5 \
	brightnessctl \
	cava \
	cliphist \
	coreutils \
	ddcutil \
	fastfetch \
	file \
	findutils \
	libnotify \
	gpu-screen-recorder \
	networkmanager \
	playerctl \
	power-profiles-daemon \
	wlsunset \
	xdg-desktop-portal-noctalia \
"
