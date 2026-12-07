module.exports = function f151(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F2477 */ };
    Object.defineProperty(exports, "PerformanceResourceTiming", obj);
    const _Object3 = Object;
    const obj1 = { enumerable: true, get: null };
    obj1.get = function get() { /* body not rendered: F2478 */ };
    Object.defineProperty(exports, "PerformanceResourceTiming_public", obj1);
    const PerformanceEntry = require(145).PerformanceEntry;
    closure_2 = _fetchStart;
    closure_3 = _requestStart;
    closure_4 = _connectStart;
    closure_5 = _connectEnd;
    closure_6 = _responseStart;
    closure_7 = _responseEnd;
    closure_8 = _responseStatus;
    closure_9 = _contentType;
    closure_10 = _encodedBodySize;
    closure_11 = _decodedBodySize;
    class PerformanceResourceTiming extends PerformanceEntry {
      constructor(global) {
        tmp1 = new tmp("resource", global, tmp4, tmp3, tmp2);
        tmp6 = closure_1_2;
        if (closure_1_2 in tmp1) {
          str = "Cannot initialize private field twice.";
          merged = Object.assign();
          return;
        } else {
          tmp1[undefined] = tmp6;
          tmp7 = closure_1_3;
          tmp1[undefined] = closure_1_3;
          tmp8 = closure_1_4;
          tmp1[undefined] = closure_1_4;
          tmp9 = closure_1_5;
          tmp1[undefined] = closure_1_5;
          tmp10 = closure_1_6;
          tmp1[undefined] = closure_1_6;
          tmp11 = closure_1_7;
          tmp1[undefined] = closure_1_7;
          tmp12 = closure_1_8;
          tmp1[undefined] = closure_1_8;
          tmp13 = closure_1_9;
          tmp1[undefined] = closure_1_9;
          tmp14 = closure_1_10;
          tmp1[undefined] = closure_1_10;
          tmp15 = closure_1_11;
          tmp1[undefined] = closure_1_11;
          ({ fetchStart: tmp5[tmp6], requestStart: tmp5[closure_1_3], connectStart: tmp5[closure_1_4], connectEnd: tmp5[closure_1_5], responseStart: tmp5[closure_1_6], responseEnd: tmp5[closure_1_7], responseStatus: tmp5[closure_1_8], contentType: tmp5[closure_1_9], encodedBodySize: tmp5[closure_1_10], decodedBodySize: tmp5[closure_1_11] } = global);
          return tmp1;
        }
      }
      toJSON() {
        obj = {};
        arraySpreadResult = HermesBuiltin.arraySpread(obj, super_.toJSON());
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
    }
    const prototype = PerformanceResourceTiming.prototype;
    Object.defineProperty(prototype, "fetchStart", { get: function fetchStart() { /* body not rendered: F2480 */ }, set: undefined });
    Object.defineProperty(prototype, "requestStart", { get: function requestStart() { /* body not rendered: F2481 */ }, set: undefined });
    Object.defineProperty(prototype, "connectStart", { get: function connectStart() { /* body not rendered: F2482 */ }, set: undefined });
    Object.defineProperty(prototype, "connectEnd", { get: function connectEnd() { /* body not rendered: F2483 */ }, set: undefined });
    Object.defineProperty(prototype, "responseStart", { get: function responseStart() { /* body not rendered: F2484 */ }, set: undefined });
    Object.defineProperty(prototype, "responseEnd", { get: function responseEnd() { /* body not rendered: F2485 */ }, set: undefined });
    Object.defineProperty(prototype, "responseStatus", { get: function responseStatus() { /* body not rendered: F2486 */ }, set: undefined });
    Object.defineProperty(prototype, "contentType", { get: function contentType() { /* body not rendered: F2487 */ }, set: undefined });
    Object.defineProperty(prototype, "encodedBodySize", { get: function encodedBodySize() { /* body not rendered: F2488 */ }, set: undefined });
    Object.defineProperty(prototype, "decodedBodySize", { get: function decodedBodySize() { /* body not rendered: F2489 */ }, set: undefined });
    closure_13 = PerformanceResourceTiming;
    closure_12 = prototype;
    closure_0 = PerformanceResourceTiming;
    closure_1 = tmp19;
    tmp19.prototype = PerformanceResourceTiming.prototype;
  }
}
