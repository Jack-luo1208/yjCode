function f561(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  function legacyBlobToArrayBufferAsync() { /* body not rendered: F4633 */ }
  closure_0 = legacyBlobToArrayBufferAsync;
  arg5.blobToArrayBufferAsync = function blobToArrayBufferAsync() { /* body not rendered: F4632 */ };
  arg5.legacyBlobToArrayBufferAsync = legacyBlobToArrayBufferAsync;
}
