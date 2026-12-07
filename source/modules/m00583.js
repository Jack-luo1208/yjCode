module.exports = function f585(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    exports.isImageType = function isImageType() { /* body not rendered: F4692 */ };
    exports.getImageInfoAsync = function getImageInfoAsync() {
  var arg0;

  closure_0 = arg0;
  if (typeof window === "undefined") {
    const size = { name: null, width: 0, height: 0 };
    size.name = closure_0.getFilename(arg0);
    return resolve(size);
  } else {
    const self = this;
    const self2 = this;
    const promise = new Promise(() => {
  var arg0, arg1;

  closure_0 = arg0;
  const image = new globalThis.Image();
  closure_1 = image;
  image.onerror = arg1;
  image.onload = function onload() { /* body not rendered: F10489 */ };
  image.src = closure_0;

});
    return promise;
  }

};
    closure_0 = require(581);
  }
}
