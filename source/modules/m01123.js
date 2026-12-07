module.exports = function f1125(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = exports;
  const obj = { enumerable: true, get() {

  return closure_1.Paths;

} };
  Object.defineProperty(exports, "Paths", obj);
  const obj1 = { enumerable: true, get() {

  return closure_2.File;

} };
  Object.defineProperty(exports, "File", obj1);
  const obj10 = { enumerable: true, get() {

  return closure_3.Directory;

} };
  Object.defineProperty(exports, "Directory", obj10);
  const obj11 = { enumerable: true, get() {

  return closure_4.UploadTask;

} };
  Object.defineProperty(exports, "UploadTask", obj11);
  const obj12 = { enumerable: true, get() {

  return closure_4.DownloadTask;

} };
  Object.defineProperty(exports, "DownloadTask", obj12);
  const obj13 = { enumerable: true, get() {

  return closure_5.DEFAULT_DEBOUNCE_MS;

} };
  Object.defineProperty(exports, "DEFAULT_DEBOUNCE_MS", obj13);
  const obj14 = { enumerable: true, get() {

  return closure_5.FileMode;

} };
  Object.defineProperty(exports, "FileMode", obj14);
  const obj15 = { enumerable: true, get() {

  return closure_5.EncodingType;

} };
  Object.defineProperty(exports, "EncodingType", obj15);
  const obj16 = { enumerable: true, get() {

  return closure_5.UploadType;

} };
  Object.defineProperty(exports, "UploadType", obj16);
  closure_1 = require(1124);
  closure_2 = require(1127);
  closure_3 = require(1125);
  closure_4 = require(1129);
  closure_5 = require(1136);
  const _module = require(1140);
  closure_6 = _module;
  const keys = Object.keys(_module);
  const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    const call = hasOwnProperty.call;
    const tmp3 = closure_0;
    if (!(tmp == call ? hasOwnProperty(arg0) : call(tmp3, arg0))) {
      const _Object2 = Object;
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F9819 */ };
      Object.defineProperty(tmp3, arg0, obj);
    }
  }

});
}
