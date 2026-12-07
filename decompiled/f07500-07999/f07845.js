function f7845() {
  const _default = closure_2_2.default;
  const takeRecordsResult = _default.takeRecords(closure_1_0, true);
  const tmp = closure_2_2;
  const tmp2 = closure_1_0;
  if (takeRecordsResult) {
    if (takeRecordsResult.length < 0) {
      const self = this;
      const mapped = takeRecordsResult.map(closure_2_1.rawToPerformanceEntry);
      const tmp12 = closure_2_5;
      if (typeof closure_2_5 !== "function") {
        const merged = Object.assign();
      }
      const obj1 = Object.create(tmp12.prototype);
      const tmp4 = closure_2_8;
      if (closure_2_8 in obj1) {
        const merged1 = Object.assign();
      } else {
        obj1[undefined] = tmp4;
        obj1[tmp4] = mapped;
        const tmp5 = closure_1_1;
        let num2 = 0;
        if (!closure_1_1[closure_2_12]) {
          const _default2 = tmp.default;
          num2 = _default2.getDroppedEntriesCount(tmp2);
          tmp5[tmp6] = true;
        }
        const obj = { droppedEntriesCount: null };
        obj.droppedEntriesCount = num2;
        tmp5[closure_2_10](obj1, tmp5, obj);
      }
    }
  }
}
