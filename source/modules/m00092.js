module.exports = function f94(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = { "0.75": "ldpi", 1: "mdpi", "1.5": "hdpi", 2: "xhdpi", 3: "xxhdpi", 4: "xxxhdpi" };
  closure_1 = 160;
  const set = new Set(["gif", "heic", "heif", "jpeg", "jpg", "ktx", "png", "webp", "xml"]);
  closure_2 = set;
  const obj = { drawableFileTypes: set, getAndroidResourceFolderName() {
  var arg0, arg1;

  if (closure_2.has(arg0.type)) {
    let text;
    if (arg1.toString() in closure_0) {
      text = tmp2[arg1.toString(arg1)];
    } else {
      const _Number = Number;
      if (Number.isFinite(arg1)) {
        if (arg1 > 0) {
          const _Math = Math;
          text = `${Math.round(arg1 * closure_1)}dpi`;
        }
      }
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("no such scale " + arg1.toString());
      throw error;
    }
    return "drawable-" + text;
  } else {
    return "raw";
  }

}, getAndroidResourceIdentifier() { /* body not rendered: F1844 */ } };
  module.exports = obj;
}
