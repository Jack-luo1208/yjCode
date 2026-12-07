function f7919(arg0) {
  if (!(arg0 instanceof ArrayBuffer)) {
    const _ArrayBuffer = ArrayBuffer;
    if (!ArrayBuffer.isView(arg0)) {
      if (arg0 instanceof closure_1_3) {
        const obj1 = { data: null, type: "blob" };
        obj1.data = arg0.data;
        return obj1;
      } else {
        const obj = { data: null, type: "string" };
        const _String = String;
        obj.data = String(arg0);
        return obj;
      }
    }
  }
  const error = new Error("Creating blobs from 'ArrayBuffer' and 'ArrayBufferView' are not supported");
  throw error;
}
