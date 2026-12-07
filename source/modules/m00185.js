module.exports = function f187(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let num;
  exports.byteLength = function byteLength() { /* body not rendered: F2722 */ };
  exports.toByteArray = function toByteArray() { /* body not rendered: F2723 */ };
  exports.fromByteArray = function fromByteArray() { /* body not rendered: F2724 */ };
  const items = [];
  closure_0 = items;
  const items1 = [];
  closure_1 = items1;
  closure_2 = typeof Uint8Array !== "undefined" ? Uint8Array : Array;
  for (let num = 0; num < "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".length; num = num + 1) {
    items[num] = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"[num];
    let charCodeAt = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charCodeAt;
    items1["ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charCodeAt(num)] = num;
  }
  items1["-".charCodeAt(0)] = 62;
  items1["_".charCodeAt(0)] = 63;
}
