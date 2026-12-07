module.exports = function f1123(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "lightColors", obj);
  const obj1 = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "darkColors", obj1);
  const obj8 = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "space", obj8);
  const obj9 = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "radius", obj9);
  const obj10 = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "font", obj10);
  const obj11 = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "MIN_TOUCH", obj11);
  exports.themeFor = function themeFor() {
  var arg0;

  let obj4;
  const obj = { mode: arg0, colors: null, space: closure_2, radius: closure_3, font: closure_4, shadow: null };
  obj.colors = arg0 === "light" ? closure_0 : closure_1;
  if (arg0 === "light") {
    const obj1 = { shadowColor: "#101828", shadowOpacity: 0.06, shadowRadius: 24, shadowOffset: null, elevation: 2 };
    obj1.shadowOffset = { width: 0, height: 8 };
    obj4 = obj1;
  } else {
    obj4 = { shadowColor: "#000000", shadowOpacity: 0.35, shadowRadius: 18, shadowOffset: null, elevation: 3 };
    obj4.shadowOffset = { width: 0, height: 6 };
  }
  obj.shadow = obj4;
  return obj;

};
  const obj12 = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "isIOS", obj12);
  const _module = require(300);
  closure_0 = { bg: "#f6f8fb", surface: "#ffffff", surfaceAlt: "#f1f5f9", surfaceRaised: "#ffffff", ink: "#16202e", ink2: "#475569", ink3: "#7b8798", line: "#dfe6ef", lineStrong: "#c9d4e3", brand: "#3b5bdb", brandSoft: "#e8edff", onBrand: "#ffffff", accent: "#0f9b8e", accentSoft: "#e3f6f3", ok: "#15803d", okSoft: "#dcfce7", warn: "#b45309", warnSoft: "#fef3c7", risk: "#b42318", riskSoft: "#fee4e2", overlay: "rgba(16,24,40,0.45)", inputBg: "#ffffff", tabBg: "#ffffff" };
  closure_1 = { bg: "#0d131b", surface: "#141c26", surfaceAlt: "#1b2531", surfaceRaised: "#18222e", ink: "#e8eef7", ink2: "#b3c0d1", ink3: "#8494a8", line: "#26313f", lineStrong: "#33404f", brand: "#7f97ff", brandSoft: "#1d2745", onBrand: "#0b1020", accent: "#35c2b0", accentSoft: "#12312e", ok: "#6ee7a8", okSoft: "#12301f", warn: "#f0b45a", warnSoft: "#3a2a12", risk: "#ff8a80", riskSoft: "#3a1c1c", overlay: "rgba(0,0,0,0.6)", inputBg: "#101822", tabBg: "#121a24" };
  closure_2 = { xs: 4, sm: 8, md: 12, lg: 16, xl: 20, xxl: 28, huge: 36 };
  closure_3 = { card: 14, control: 12, chip: 8, pill: 999, sheet: 20 };
  closure_4 = { display: 28, h1: 22, h2: 18, body: 14, label: 13, caption: 12, micro: 11 };
  closure_5 = 44;
  closure_6 = false;
}
