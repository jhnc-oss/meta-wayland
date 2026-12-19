SUMMARY = "Nerd fonts - Symbols Only"
LICENSE = "OFL-1.1"
LIC_FILES_CHKSUM = "file://LICENSE;md5=a4872f050df7934fcdccc9d296b38905"

SRC_URI = "https://raw.githubusercontent.com/ryanoasis/nerd-fonts/v${PV}/patched-fonts/NerdFontsSymbolsOnly/SymbolsNerdFont-Regular.ttf;name=regular"
SRC_URI += "https://raw.githubusercontent.com/ryanoasis/nerd-fonts/v${PV}/patched-fonts/NerdFontsSymbolsOnly/SymbolsNerdFontMono-Regular.ttf;name=mono"
SRC_URI += "https://raw.githubusercontent.com/ryanoasis/nerd-fonts/v${PV}/LICENSE;name=license"

SRC_URI[regular.sha256sum] = "2839f0a572d4559f3f17a6fb74b8772e183f0c0a47150998ab194932cad55829"
SRC_URI[mono.sha256sum] = "fe471e538392f51910faab985fa8e192a39dd3426125edd15b71b3680df0e749"
SRC_URI[license.sha256sum] = "1f6ad4edae6479aaace3112ede5279a23284ae54b2a34db66357aef5f64df160"

inherit fontcache

S = "${UNPACKDIR}"

do_install() {
	install -d ${D}${datadir}/fonts/truetype
	for file in ${S}/*.ttf; do
		install -m644 $file ${D}${datadir}/fonts/truetype
	done
}

FILES:${PN} = "${datadir}/fonts/truetype"
