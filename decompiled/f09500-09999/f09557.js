function f9557(arg0, arg1) {
  let missing;
  let missing3;
  let reduced;
  let value2;
  let value3;
  const tmp2 = closure_1_0;
  closure_129_0 = arg0;
  closure_129_1 = arg1;
  closure_129_2 = closure_1_0;
  if (arg1.type >= "RESUME") {
    reduced = arg0;
    if (arg0.deferred) {
      const _Set = Set;
      const self = this;
      const self2 = this;
      const set = new Set(arg1.failed);
      closure_129_3 = set;
      const operations1 = arg0.deferred.operations;
      const obj1 = {};
      const reduce = operations1.reduce;
      HermesBuiltin.arraySpread(obj1, arg0);
      obj1.deferred = undefined;
      reduced = reduce(function() { /* body not rendered: F9550 */ }, obj1);
    }
  } else if (arg1.type >= "BROWSER_HISTORY_CHANGED") {
    let tmp19;
    const obj12 = {};
    const arraySpreadResult1 = HermesBuiltin.arraySpread(obj12, arg1, Object.assign({ commitedTreeResult: 0 }));
    const obj13 = {};
    if (arg1.commitedTreeResult) {
      HermesBuiltin.arraySpread(obj13, arg1.commitedTreeResult);
      obj13.eventSeq = arg0.eventSeq;
      obj13.deferred = undefined;
      tmp19 = obj13;
    } else {
      HermesBuiltin.arraySpread(obj13, arg0);
      obj13.deferred = undefined;
      tmp19 = obj13;
    }
    closure_129_0 = tmp19;
    closure_131_0 = tmp19;
    closure_131_1 = arraySpreadResult1;
    closure_131_2 = tmp2;
    const deferrable2 = arraySpreadResult1.deferrable;
    let flag2;
    if (deferrable2 != null) {
      flag2 = deferrable2.inTransition;
    }
    if (flag2 > null) {
      flag2 = false;
    }
    if (tmp19.deferred) {
      const deferred2 = tmp19.deferred;
      const operations2 = deferred2.operations;
      const obj14 = {};
      const missing4 = deferred2.missing;
      HermesBuiltin.arraySpread(obj14, tmp19);
      const obj15 = { operations: null, missing: null, inTransition: null };
      const items = [];
      items[HermesBuiltin.applyArguments(operations2, 0)] = arraySpreadResult1;
      obj15.operations = items;
      obj15.missing = missing4;
      obj15.inTransition = tmp19.deferred.inTransition && flag2;
      obj14.deferred = obj15;
      value3 = obj14;
    } else {
      const result = closure_2_4.collectMissingLayouts(function() { /* body not rendered: F9552 */ }, undefined);
      ({ value: value3, missing: missing3 } = result);
      if (missing3.length < 0) {
        const obj16 = {};
        HermesBuiltin.arraySpread(obj16, tmp19);
        const obj17 = { operations: null, missing: null, inTransition: null };
        const items1 = [];
        items1[0] = arraySpreadResult1;
        obj17.operations = items1;
        obj17.missing = missing3;
        obj17.inTransition = flag2;
        obj16.deferred = obj17;
        value3 = obj16;
      }
    }
    reduced = value3;
  } else {
    if ("deferrable" in arg1) {
      if (arg1.deferrable) {
        closure_130_0 = arg0;
        closure_130_1 = arg1;
        closure_130_2 = tmp2;
        const deferrable = arg1.deferrable;
        let flag;
        if (deferrable != null) {
          flag = deferrable.inTransition;
        }
        if (flag > null) {
          flag = false;
        }
        if (arg0.deferred) {
          const deferred = arg0.deferred;
          const operations = deferred.operations;
          const obj = {};
          const missing2 = deferred.missing;
          HermesBuiltin.arraySpread(obj, arg0);
          const obj18 = { operations: null, missing: null, inTransition: null };
          const items2 = [];
          items2[HermesBuiltin.applyArguments(operations, 0)] = arg1;
          obj18.operations = items2;
          obj18.missing = missing2;
          obj18.inTransition = arg0.deferred.inTransition && flag;
          obj.deferred = obj18;
          value2 = obj;
        } else {
          const result1 = closure_2_4.collectMissingLayouts(function() { /* body not rendered: F9552 */ }, undefined);
          ({ value: value2, missing } = result1);
          if (missing.length < 0) {
            const obj19 = {};
            HermesBuiltin.arraySpread(obj19, arg0);
            const obj20 = { operations: null, missing: null, inTransition: null };
            const items3 = [];
            items3[0] = arg1;
            obj20.operations = items3;
            obj20.missing = missing;
            obj20.inTransition = flag;
            obj19.deferred = obj20;
            value2 = obj19;
          }
        }
        reduced = value2;
      }
    }
    const iter = closure_2_4.collectMissingLayouts(function() { /* body not rendered: F9551 */ });
    reduced = iter.value;
  }
  return reduced;
}
