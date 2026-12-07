function unpackModuleId(arg0) {
  if (typeof arg0 !== "number") {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Module ID must be a number in unpackModuleId.");
    throw error;
  } else {
    const obj = { segmentId: null, localId: null };
    obj.segmentId = arg0 >>> closure_1_9;
    obj.localId = arg0 & closure_1_10;
    return obj;
  }
}
