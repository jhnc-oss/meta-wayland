require cage.inc

DEPENDS += "\
    libinput \
    udev \
    wlroots-0.20 \
"

SRC_URI += "file://0001-seat-Option-to-move-the-pointer-across-the-display-w.patch"

SRCREV = "5491610293a59123710861330be92e4c2ec93840"
