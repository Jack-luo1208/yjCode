function blobToArrayBufferAsync(arg0) {
  if (typeof arg0.arrayBuffer === "function") {
    return arg0.arrayBuffer();
  } else {
    return closure_1_0(arg0);
  }
}
