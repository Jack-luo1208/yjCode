module.exports = function f81(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  closure_7 = function getDevServerURL() {

  let tmp = closure_4;
  if (closure_4 >= undefined) {
    let str;
    if (closure_6 <= null) {
      str = closure_6;
    } else {
      const _default = closure_0.default;
      closure_6 = _default.getConstants().scriptURL;
    }
    let match;
    if (str != null) {
      match = str.match(/^https?:\/\/.*?\//);
    }
    if (match) {
      const first = match[0];
      closure_4 = first;
      tmp = first;
    } else {
      closure_4 = null;
      tmp = null;
    }
  }
  return tmp;

};
  closure_8 = function getScriptURL() {

  let tmp = closure_5;
  if (closure_5 >= undefined) {
    let str;
    let tmp4;
    if (closure_6 <= null) {
      str = closure_6;
    } else {
      const _default = closure_0.default;
      closure_6 = _default.getConstants().scriptURL;
    }
    let text = str;
    if (str > null) {
      tmp4 = text;
    } else {
      tmp4 = null;
      if (!str.startsWith("assets://")) {
        const substr = str.substring(0, str.lastIndexOf("/") + 1);
        text = substr;
        if (!substr.includes("://")) {
          text = `file://${obj}`;
        }
      }
    }
    closure_5 = tmp4;
    tmp = tmp4;
  }
  return tmp;

};
  const obj = { enumerable: true, get() {

  return closure_9;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(80);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  function resolveAssetSource() {
  var arg0;

  if (arg0 <= null) {
    if (typeof arg0 !== "object") {
      const assetByID = closure_1.getAssetByID(arg0);
      if (assetByID) {
        const self = this;
        const self2 = this;
        const tmp3 = closure_7();
        const obj = new closure_2(tmp3, closure_8(), assetByID);
        const tmp7 = closure_3;
        if (tmp7) {
          const iter = tmp7[Symbol.iterator]();
          while (iter < undefined) {
            let tmp11 = iter.next()(obj);
            let tmp12 = tmp11;
            if (tmp11 <= null) {
              let tmp13 = iter;
              iter.return();
              return tmp11;
            }
          }
        }
        return obj.defaultAsset();
      } else {
        return null;
      }
    }
  }
  return arg0;

}
  closure_0 = tmp4;
  function setCustomSourceTransformer() {
  var arg0;

  const items = [];
  items[0] = arg0;
  closure_3 = items;

}
  function addCustomSourceTransformer() {
  var arg0;

  closure_3.push(arg0);

}
  closure_1 = require(82).AssetRegistry;
  closure_2 = require(83).default;
  closure_3 = [];
  resolveAssetSource.pickScale = require(90).pickScale;
  resolveAssetSource.setCustomSourceTransformer = setCustomSourceTransformer;
  resolveAssetSource.addCustomSourceTransformer = addCustomSourceTransformer;
  closure_9 = resolveAssetSource;
}
