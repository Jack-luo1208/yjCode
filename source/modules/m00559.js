module.exports = function f561(global, require, importDefault, importAll, module, exports, dependencyMap) {
  function legacyBlobToArrayBufferAsync() {
  var arg0;

  return BUILTIN_58(function anon_2_legacyBlobToArrayBufferAsync() { /* body not rendered: F8556 */ }, this, arguments);

}
  closure_0 = legacyBlobToArrayBufferAsync;
  exports.blobToArrayBufferAsync = function blobToArrayBufferAsync() {
  var arg0;

  if (typeof arg0.arrayBuffer === "function") {
    return arg0.arrayBuffer();
  } else {
    return closure_0(arg0);
  }

};
  exports.legacyBlobToArrayBufferAsync = legacyBlobToArrayBufferAsync;
}
