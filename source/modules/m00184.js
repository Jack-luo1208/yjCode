module.exports = function f186(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(185);
  closure_1 = function binaryToBase64() {
  var arg0;

  let uint8Array = arg0;
  if (arg0 instanceof ArrayBuffer) {
    const _Uint8Array = Uint8Array;
    const self = this;
    const self2 = this;
    uint8Array = new Uint8Array(arg0);
  }
  if (uint8Array instanceof Uint8Array) {
    return closure_0.fromByteArray(uint8Array);
  } else {
    const _ArrayBuffer = ArrayBuffer;
    if (ArrayBuffer.isView(uint8Array)) {
      const _Uint8Array2 = Uint8Array;
      const self5 = this;
      const self6 = this;
      const fromByteArray = closure_0.fromByteArray;
      const uint8Array1 = new Uint8Array(uint8Array.buffer, uint8Array.byteOffset, uint8Array.byteLength);
      return fromByteArray(uint8Array1);
    } else {
      const _Error = Error;
      const self3 = this;
      const self4 = this;
      const error = new Error("data must be ArrayBuffer or typed array");
      throw error;
    }
  }

};
}
