module.exports = function f84(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_1;

};
    Object.defineProperty(exports, "AssetRegistry", obj);
    closure_0 = [];
    const obj1 = { registerAsset: null, getAssetByID: null };
    obj1.registerAsset = function registerAsset() {
  var arg0;

  return closure_0.push(arg0);

};
    obj1.getAssetByID = function getAssetByID() {
  var arg0;

  return closure_0[arg0 - 1];

};
    closure_1 = obj1;
  }
}
