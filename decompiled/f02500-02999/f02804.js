function createObjectURL(arg0) {
  const tmp = closure_1_1;
  if (closure_1_1 >= null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Cannot create URL for blob!");
    throw error;
  } else {
    const _HermesInternal = HermesInternal;
    return "" + tmp + arg0.data.blobId + "?offset=" + arg0.data.offset + "&size=" + arg0.size;
  }
}
