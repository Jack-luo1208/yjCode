function toJSON() {
  const obj = {};
  HermesBuiltin.arraySpread(obj, super_.toJSON());
  obj.processingStart = this[closure_1_7];
  obj.processingEnd = this[closure_1_8];
  obj.interactionId = this[closure_1_9];
  return obj;
}
