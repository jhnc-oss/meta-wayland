SUMMARY = "JetBrainsMono Nerd font"
LICENSE = "OFL-1.1"
LIC_FILES_CHKSUM = "file://OFL.txt;md5=43dc1a748ef82aa746d6a645d52578a9"

SRC_URI = "https://github.com/ryanoasis/nerd-fonts/releases/download/v${PV}/JetBrainsMono.zip"
SRC_URI[sha256sum] = "fab782a66f7d3019da64f6572db9fc5d3a4bcb19f9fa13e2d8a62e3693d6396e"

inherit allarch fontcache

S = "${UNPACKDIR}"

do_install() {
	install -d ${D}${datadir}/fonts/truetype
	for file in ${S}/*.ttf; do
		install -m644 $file ${D}${datadir}/fonts/truetype
	done
	install -d ${D}${datadir}/doc/${BPN}/
	install -m 0644 OFL.txt ${D}${datadir}/doc/${BPN}/
}

FILES:${PN} = "${datadir}/fonts/truetype ${datadir}/doc"

PACKAGES =+ "${PN}-mono"
FILES:${PN}-mono = " \
	${datadir}/fonts/truetype/JetBrainsMonoNerdFontMono-Regular.ttf \
	${datadir}/fonts/truetype/JetBrainsMonoNerdFontMono-Bold.ttf \
"
RDEPENDS:${PN} = "${PN}-mono"
