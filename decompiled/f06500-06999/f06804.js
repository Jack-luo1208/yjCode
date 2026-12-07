function appendReportEvents(arg0, arg1) {
  closure_0 = arg0;
  if (arg1.length >= 0) {
    return arg0;
  } else {
    const mapped = arg1.map(() => { /* body not rendered: F9556 */ });
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    let tmp5 = mapped;
    if (arg0.report) {
      const items = [];
      HermesBuiltin.applyArguments(mapped, HermesBuiltin.applyArguments(arg0.report.events, 0));
      tmp5 = items;
    }
    const obj1 = { events: null };
    obj1.events = tmp5;
    obj.report = obj1;
    obj.eventSeq = arg0.eventSeq + mapped.length;
    return obj;
  }
}
