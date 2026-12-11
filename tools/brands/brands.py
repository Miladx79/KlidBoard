# Brand table for Quick Info icons (banks, card networks / wallets, crypto).
# Bank logos: zegond/logos-per-banks (CC0-1.0). Crypto: spothq/cryptocurrency-icons (CC0-1.0).
# Card networks and missing coins: simple-icons (CC0-1.0). BIN / Sheba codes: public Shetab tables.
BANKS = [
 # key, fa, en, zegond file, color, card BINs, sheba bank codes
 ("melli","بانک ملی","Bank Melli","Melli","#0A4D8C","603799","017"),
 ("mellat","بانک ملت","Bank Mellat","Mellat","#D12236","610433,991975","012"),
 ("sepah","بانک سپه","Bank Sepah","Sepah","#0093DD","589210","015"),
 ("tejarat","بانک تجارت","Tejarat Bank","Tejarat","#1E2C7A","627353,585983","018"),
 ("saderat","بانک صادرات","Bank Saderat","Saderat","#29166F","603769","019"),
 ("keshavarzi","بانک کشاورزی","Keshavarzi Bank","Keshavarzi","#1F6F1A","603770,639217","016"),
 ("maskan","بانک مسکن","Bank Maskan","Maskan","#E3241B","628023","014"),
 ("refah","بانک رفاه کارگران","Refah Bank","Refah","#1E7A00","589463","013"),
 ("pasargad","بانک پاسارگاد","Bank Pasargad","Pasargad","#E0A800","502229,639347","057"),
 ("parsian","بانک پارسیان","Parsian Bank","Parsian","#A10F1F","622106,639194,627884","054"),
 ("saman","بانک سامان","Saman Bank","Saman","#00AAE8","621986","056"),
 ("eghtesad","بانک اقتصاد نوین","EN Bank","Eghtesad_Novin","#5C2E91","627412","055"),
 ("ayandeh","بانک آینده","Ayandeh Bank","Ayandeh","#6B3E1E","636214","062"),
 ("shahr","بانک شهر","Shahr Bank","Shahr","#D00000","502806,504706","061"),
 ("dey","بانک دی","Dey Bank","Dey","#008A9F","502938","066"),
 ("karafarin","بانک کارآفرین","Karafarin Bank","Karafarin","#168474","627488,502910","053"),
 ("sina","بانک سینا","Sina Bank","Sina","#16469C","639346","059"),
 ("sarmayeh","بانک سرمایه","Sarmayeh Bank","Sarmayeh","#6D6E71","639607","058"),
 ("postbank","پست بانک","Post Bank","Postbank","#008840","627760","021"),
 ("tosee_saderat","بانک توسعه صادرات","EDBI","Tosee_Saderat","#066E16","627648,207177","020"),
 ("tosee_taavon","بانک توسعه تعاون","Tose'e Ta'avon","Tosee_Taavon","#0B8A93","502908","022"),
 ("sanat_madan","بانک صنعت و معدن","Sanat va Madan","Sanat_Madan","#0F317E","627961","011"),
 ("gardeshgari","بانک گردشگری","Gardeshgari Bank","Gardeshgari","#AF0A0F","505416","064"),
 ("iranzamin","بانک ایران زمین","Iran Zamin Bank","Iran_Zamin","#490FA2","505785","069"),
 ("khavarmianeh","بانک خاورمیانه","Middle East Bank","Khavar_Mianeh","#F7941E","585947,505809","078"),
 ("mehriran","بانک قرض‌الحسنه مهر ایران","Mehr Iran","Mehr_Iran","#00A653","606373","060"),
 ("resalat","بانک قرض‌الحسنه رسالت","Resalat","Resalat","#0092CF","504172","070"),
 ("melal","موسسه اعتباری ملل","Melal","Melall","#37389A","606256","075"),
 ("noor","موسسه اعتباری نور","Noor","Noor","#11B8C7","507677","080"),
 ("ghavamin","بانک قوامین (سپه)","Ghavamin","Ghavamin","#0E8A42","639599","052"),
 ("ansar","بانک انصار (سپه)","Ansar","Ansar","#1C5E3A","627381","063"),
 ("hekmat","بانک حکمت (سپه)","Hekmat","Hekmat","#0057A1","636949","065"),
 ("kosar","موسسه کوثر (سپه)","Kosar","Kosar","#2D6E3E","505801","073"),
 ("mehreghtesad","بانک مهر اقتصاد (سپه)","Mehr Eghtesad","Mehr_Eghtesad","#00A653","639370","079"),
 ("iran_venezuela","بانک ایران و ونزوئلا","Iran-Venezuela","Iran_Venezuela","#3437A1","581874","095"),
 ("markazi","بانک مرکزی","Central Bank","Bank_Markazi","#1B4B7A","636795","010"),
 ("blu","بلو بانک","Blu Bank","*blu","#3094EA","62198618,62198619",""),
]
# key, title, simple-icons slug, colour, card prefixes (regex-ish handled in Java)
NETS = [
 ("visa","Visa","visa","#1A1F71"),("mastercard","Mastercard","mastercard","#EB001B"),("paypal","PayPal","paypal","#002991"),
 ("amex","American Express","americanexpress","#2E77BC"),("discover","Discover","discover","#FF6000"),("jcb","JCB","jcb","#0B4EA2"),
 ("diners","Diners Club","dinersclub","#004C97"),("applepay","Apple Pay","applepay","#000000"),("googlepay","Google Pay","googlepay","#4285F4"),
 ("wise","Wise","wise","#163300"),("revolut","Revolut","revolut","#191C1F"),("payoneer","Payoneer","payoneer","#FF4800"),
 ("stripe","Stripe","stripe","#635BFF"),("webmoney","WebMoney","webmoney","#036CB5"),("binance","Binance","binance","#F0B90B"),
]
# Binance spot majors (by market cap / USDT volume, 2026-12); icon from spothq, else simple-icons, else letters
COINS = [
 ("btc","Bitcoin"),("eth","Ethereum"),("usdt","Tether"),("bnb","BNB"),("sol","Solana"),("xrp","XRP"),("usdc","USD Coin"),
 ("doge","Dogecoin"),("ada","Cardano"),("trx","TRON"),("ton","Toncoin"),("avax","Avalanche"),("shib","Shiba Inu"),
 ("link","Chainlink"),("dot","Polkadot"),("bch","Bitcoin Cash"),("ltc","Litecoin"),("near","NEAR"),("pol","Polygon"),
 ("uni","Uniswap"),("xlm","Stellar"),("atom","Cosmos"),("etc","Ethereum Classic"),("fil","Filecoin"),("icp","Internet Computer"),
 ("apt","Aptos"),("arb","Arbitrum"),("op","Optimism"),("xmr","Monero"),("dash","Dash"),("zec","Zcash"),("aave","Aave"),
 ("algo","Algorand"),("hbar","Hedera"),("sui","Sui"),("pepe","Pepe"),("sand","The Sandbox"),("mana","Decentraland"),
 ("grt","The Graph"),("vet","VeChain"),("theta","Theta"),("eos","EOS"),("xtz","Tezos"),("neo","NEO"),("mkr","Maker"),
 ("crv","Curve"),("1inch","1inch"),("snx","Synthetix"),("chz","Chiliz"),("zil","Zilliqa"),("bat","BAT"),("dai","Dai"),
 ("paxg","PAX Gold"),("wld","Worldcoin"),("tao","Bittensor"),("ena","Ethena"),
]
SI_COIN = {"ton":("ton","#0098EA"),"near":("near","#00C08B"),"pol":("polygon","#7B3FE4"),"op":("optimism","#FF0420"),
           "hbar":("hedera","#222222"),"sui":("sui","#4DA2FF")}
LETTER_COIN = {"shib":"#FFA409","apt":"#0F1923","arb":"#28A0F0","pepe":"#3D9A3F","wld":"#1C1C1C","tao":"#2B2B2B","ena":"#111111"}
SPOT_ALIAS = {"pol":"matic"}
