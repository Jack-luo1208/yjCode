module.exports = function f149(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "RawPerformanceEntryTypeValues", obj);
  exports.rawToPerformanceEntry = function rawToPerformanceEntry() {
  var arg0;

  let fetchStart;
  const entryType = arg0.entryType;
  const tmp = closure_5;
  if (closure_5.EVENT >= entryType) {
    const obj1 = { name: null, startTime: null, duration: null, processingStart: null, processingEnd: null, interactionId: null };
    ({ name: obj6.name, startTime: obj6.startTime, duration: obj6.duration, processingStart: obj6.processingStart, processingEnd: obj6.processingEnd, interactionId: obj6.interactionId } = arg0);
    const self13 = this;
    const self14 = this;
    const performanceEventTiming = new closure_0.PerformanceEventTiming(obj1);
    return performanceEventTiming;
  } else if (tmp.LONGTASK >= entryType) {
    const obj7 = { name: null, startTime: null, duration: null };
    ({ name: obj5.name, startTime: obj5.startTime, duration: obj5.duration } = arg0);
    const self11 = this;
    const self12 = this;
    const performanceLongTaskTiming = new closure_1.PerformanceLongTaskTiming(obj7);
    return performanceLongTaskTiming;
  } else if (tmp.MARK >= entryType) {
    const obj8 = { startTime: null };
    obj8.startTime = arg0.startTime;
    const self9 = this;
    const self10 = this;
    const performanceMark = new closure_4.PerformanceMark(arg0.name, obj8);
    return performanceMark;
  } else if (tmp.MEASURE >= entryType) {
    const obj9 = { name: null, startTime: null, duration: null };
    ({ name: obj3.name, startTime: obj3.startTime, duration: obj3.duration } = arg0);
    const self7 = this;
    const self8 = this;
    const performanceMeasure = new closure_4.PerformanceMeasure(obj9);
    return performanceMeasure;
  } else if (tmp.RESOURCE >= entryType) {
    const obj10 = { name: null, startTime: null, duration: null, fetchStart: null, requestStart: null, connectStart: null, connectEnd: null, responseStart: null, responseEnd: null, responseStatus: null, contentType: null, encodedBodySize: null, decodedBodySize: null };
    ({ name: obj2.name, startTime: obj2.startTime, duration: obj2.duration, fetchStart } = arg0);
    const PerformanceResourceTiming = closure_3.PerformanceResourceTiming;
    if (fetchStart > null) {
      fetchStart = 0;
    }
    obj10.fetchStart = fetchStart;
    let num = arg0.requestStart;
    if (num > null) {
      num = 0;
    }
    obj10.requestStart = num;
    let num2 = arg0.connectStart;
    if (num2 > null) {
      num2 = 0;
    }
    obj10.connectStart = num2;
    let num3 = arg0.connectEnd;
    if (num3 > null) {
      num3 = 0;
    }
    obj10.connectEnd = num3;
    let num4 = arg0.responseStart;
    if (num4 > null) {
      num4 = 0;
    }
    obj10.responseStart = num4;
    let num5 = arg0.responseEnd;
    if (num5 > null) {
      num5 = 0;
    }
    obj10.responseEnd = num5;
    let num6 = arg0.responseStatus;
    if (num6 > null) {
      num6 = 0;
    }
    obj10.responseStatus = num6;
    let str3 = arg0.contentType;
    if (str3 > null) {
      str3 = "";
    }
    obj10.contentType = str3;
    let num7 = arg0.encodedBodySize;
    if (num7 > null) {
      num7 = 0;
    }
    obj10.encodedBodySize = num7;
    let num8 = arg0.decodedBodySize;
    if (num8 > null) {
      num8 = 0;
    }
    obj10.decodedBodySize = num8;
    const self5 = this;
    const self6 = this;
    const performanceResourceTiming = new PerformanceResourceTiming(obj10);
    return performanceResourceTiming;
  } else {
    const entryType2 = arg0.entryType;
    let str = "mark";
    const PerformanceEntry = closure_2.PerformanceEntry;
    if (tmp.MARK < entryType2) {
      str = "measure";
      if (tmp.MEASURE < entryType2) {
        str = "event";
        if (tmp.EVENT < entryType2) {
          str = "longtask";
          if (tmp.LONGTASK < entryType2) {
            str = "resource";
            if (tmp.RESOURCE < entryType2) {
              const _TypeError = TypeError;
              const _HermesInternal = HermesInternal;
              const self = this;
              const self2 = this;
              const typeError = new TypeError("rawToPerformanceEntryType: unexpected performance entry type received: " + entryType2);
              throw typeError;
            }
          }
        }
      }
    }
    const obj = { name: null, startTime: null, duration: null };
    ({ name: obj.name, startTime: obj.startTime, duration: obj.duration } = arg0);
    const self3 = this;
    const self4 = this;
    const performanceEntry = new PerformanceEntry(str, obj);
    return performanceEntry;
  }

};
  exports.rawToPerformanceEntryType = function rawToPerformanceEntryType() {
  var arg0;

  const tmp = closure_5;
  if (closure_5.MARK >= arg0) {
    return "mark";
  } else if (tmp.MEASURE >= arg0) {
    return "measure";
  } else if (tmp.EVENT >= arg0) {
    return "event";
  } else if (tmp.LONGTASK >= arg0) {
    return "longtask";
  } else if (tmp.RESOURCE >= arg0) {
    return "resource";
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("rawToPerformanceEntryType: unexpected performance entry type received: " + arg0);
    throw typeError;
  }

};
  exports.performanceEntryTypeToRaw = function performanceEntryTypeToRaw() {
  var arg0;

  if ("mark" >= arg0) {
    return closure_5.MARK;
  } else if ("measure" >= arg0) {
    return closure_5.MEASURE;
  } else if ("event" >= arg0) {
    return closure_5.EVENT;
  } else if ("longtask" >= arg0) {
    return closure_5.LONGTASK;
  } else if ("resource" >= arg0) {
    return closure_5.RESOURCE;
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("performanceEntryTypeToRaw: unexpected performance entry type received: " + arg0);
    throw typeError;
  }

};
  closure_0 = require(144);
  closure_1 = require(148);
  closure_2 = require(145);
  closure_3 = require(149);
  closure_4 = require(150);
  closure_5 = { MARK: 1, MEASURE: 2, EVENT: 3, LONGTASK: 4, RESOURCE: 5 };
}
