function toJSON() {
  const obj = {};
  HermesBuiltin.arraySpread(obj, super_.toJSON());
  obj.fetchStart = this[closure_1_2];
  obj.requestStart = this[closure_1_3];
  obj.connectStart = this[closure_1_4];
  obj.connectEnd = this[closure_1_5];
  obj.responseStart = this[closure_1_6];
  obj.responseEnd = this[closure_1_7];
  obj.responseStatus = this[closure_1_8];
  ({ contentType: obj.contentType, encodedBodySize: obj.encodedBodySize, decodedBodySize: obj.decodedBodySize } = this);
  return obj;
}
