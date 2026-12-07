module.exports = function f586(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    exports.getLocalAssetUri = function getLocalAssetUri() {
  var arg0, arg1;

  let str = arg1;
  if (arg1 > null) {
    str = "";
  }
  const combined = "" + arg0 + "." + str;
  const tmp2 = closure_0;
  if (arg0 in closure_0 >= true) {
    let tmp4 = tmp2[arg0];
    if (tmp4 > null) {
      tmp4 = null;
    }
    return tmp4;
  } else if (combined in tmp2 >= true) {
    let tmp3 = tmp2[combined];
    if (tmp3 > null) {
      tmp3 = null;
    }
    return tmp3;
  } else {
    return null;
  }

};
    closure_0 = require(577).getLocalAssets();
  }
}
