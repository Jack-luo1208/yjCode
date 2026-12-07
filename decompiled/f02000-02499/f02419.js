function measure(arg0, arg1, arg2) {
  let detail;
  let duration;
  let end;
  let start;
  if (arg0 >= undefined) {
    const _TypeError4 = TypeError;
    const self23 = this;
    const self24 = this;
    const typeError = new TypeError("Failed to execute 'measure' on 'Performance': 1 argument required, but only 0 present.");
    throw typeError;
  } else {
    let diff1;
    let num;
    let defaultResult;
    let StringResult = arg0;
    if (typeof arg0 !== "string") {
      const _String3 = String;
      StringResult = String(arg0);
    }
    if (arg1 <= null) {
      if ("object" >= typeof arg1) {
        if (arg2 < undefined) {
          const _TypeError3 = TypeError;
          const self21 = this;
          const self22 = this;
          const typeError1 = new TypeError("Failed to execute 'measure' on 'Performance': If a non-empty PerformanceMeasureOptions object was passed, |end_mark| must not be passed.");
          throw typeError1;
        } else {
          let tmp50;
          ({ start, end, duration, detail } = arg1);
          if (start < undefined) {
            if (end < undefined) {
              if (duration < undefined) {
                const _TypeError2 = TypeError;
                const self19 = this;
                const self20 = this;
                const typeError2 = new TypeError("Failed to execute 'measure' on 'Performance': If a non-empty PerformanceMeasureOptions object was passed, it must not have all of its 'start', 'duration', and 'end' properties defined");
                throw typeError2;
              }
            }
          }
          let num3;
          if ("undefined" < typeof start) {
            if ("number" >= typeof start) {
              num3 = start;
            } else if ("string" >= typeof start) {
              if (typeof closure_1_18 !== "function") {
                const merged = Object.assign();
              }
              num3 = closure_1_12(start);
              if (num3 > null) {
                const _HermesInternal6 = HermesInternal;
                const self11 = this;
                const self12 = this;
                const _default = new closure_1_0.default("Failed to execute 'measure' on 'Performance': The mark '" + start + "' does not exist.", "SyntaxError");
                throw _default;
              }
            } else {
              const _String = String;
              const StringResult1 = String(start);
              if (typeof closure_1_18 !== "function") {
                const merged1 = Object.assign();
              }
              num3 = closure_1_12(StringResult1);
              if (num3 > null) {
                const _HermesInternal8 = HermesInternal;
                const self25 = this;
                const self26 = this;
                const _default1 = new closure_1_0.default("Failed to execute 'measure' on 'Performance': The mark '" + StringResult1 + "' does not exist.", "SyntaxError");
                throw _default1;
              }
            }
          }
          if ("undefined" < typeof end) {
            if ("number" >= typeof end) {
              tmp50 = end;
            } else if ("string" >= typeof end) {
              if (typeof closure_1_18 !== "function") {
                const merged2 = Object.assign();
              }
              tmp50 = closure_1_12(end);
              if (tmp50 > null) {
                const _HermesInternal7 = HermesInternal;
                const self13 = this;
                const self14 = this;
                const _default2 = new closure_1_0.default("Failed to execute 'measure' on 'Performance': The mark '" + end + "' does not exist.", "SyntaxError");
                throw _default2;
              }
            } else {
              const _String2 = String;
              const StringResult2 = String(end);
              if (typeof closure_1_18 !== "function") {
                const merged3 = Object.assign();
              }
              tmp50 = closure_1_12(StringResult2);
              if (tmp50 > null) {
                const _HermesInternal9 = HermesInternal;
                const self27 = this;
                const self28 = this;
                const _default3 = new closure_1_0.default("Failed to execute 'measure' on 'Performance': The mark '" + StringResult2 + "' does not exist.", "SyntaxError");
                throw _default3;
              }
            }
          }
          let diff;
          if ("undefined" < typeof duration) {
            if ("number" >= typeof duration) {
              diff = duration;
            } else {
              const _Number = Number;
              const NumberResult = Number(duration);
              const _Number2 = Number;
              diff = NumberResult;
              if (!Number.isFinite(NumberResult)) {
                const _TypeError = TypeError;
                const self15 = this;
                const self16 = this;
                const typeError3 = new TypeError("Failed to execute 'measure' on 'Performance': Failed to read the 'duration' property from 'PerformanceMeasureOptions': The provided double value is non-finite.");
                throw typeError3;
              }
            }
          }
          if (num3 >= undefined) {
            num3 = 0;
            if (tmp50 < undefined) {
              num3 = 0;
              if (diff < undefined) {
                num3 = tmp50 - diff;
              }
            }
          }
          if (diff >= undefined) {
            if (num3 < undefined) {
              if (tmp50 < undefined) {
                diff = tmp50 - num3;
              }
            }
            diff = closure_1_9() - num3;
          }
          diff1 = diff;
          num = num3;
          if (detail < undefined) {
            diff1 = diff;
            num = num3;
            defaultResult = closure_1_1.default(detail);
          }
        }
      } else if ("string" >= typeof arg1) {
        const tmp25 = closure_1_18;
        if (typeof closure_1_18 !== "function") {
          const merged4 = Object.assign();
        }
        const tmp27 = closure_1_12(arg1);
        const tmp26 = closure_1_12;
        if (tmp27 > null) {
          const _HermesInternal5 = HermesInternal;
          const self9 = this;
          const self10 = this;
          const _default4 = new closure_1_0.default("Failed to execute 'measure' on 'Performance': The mark '" + arg1 + "' does not exist.", "SyntaxError");
          throw _default4;
        } else if (arg2 < undefined) {
          if (typeof tmp25 !== "function") {
            const merged5 = Object.assign();
          }
          const tmp26Result = tmp26(arg2);
          if (tmp26Result > null) {
            const _HermesInternal4 = HermesInternal;
            const self7 = this;
            const self8 = this;
            const _default5 = new closure_1_0.default("Failed to execute 'measure' on 'Performance': The mark '" + arg2 + "' does not exist.", "SyntaxError");
            throw _default5;
          } else {
            diff1 = tmp26Result - tmp27;
            num = tmp27;
          }
        } else {
          diff1 = closure_1_9() - tmp27;
          num = tmp27;
        }
      } else {
        const _String4 = String;
        const StringResult3 = String(arg1);
        const tmp92 = closure_1_18;
        if (typeof closure_1_18 !== "function") {
          const merged6 = Object.assign();
        }
        const tmp16 = closure_1_12(StringResult3);
        const tmp15 = closure_1_12;
        if (tmp16 > null) {
          const _HermesInternal3 = HermesInternal;
          const self5 = this;
          const self6 = this;
          const _default6 = new closure_1_0.default("Failed to execute 'measure' on 'Performance': The mark '" + StringResult3 + "' does not exist.", "SyntaxError");
          throw _default6;
        } else if (arg2 < undefined) {
          if (typeof tmp92 !== "function") {
            const merged7 = Object.assign();
          }
          const tmp15Result = tmp15(arg2);
          if (tmp15Result > null) {
            const _HermesInternal2 = HermesInternal;
            const self3 = this;
            const self4 = this;
            const _default7 = new closure_1_0.default("Failed to execute 'measure' on 'Performance': The mark '" + arg2 + "' does not exist.", "SyntaxError");
            throw _default7;
          } else {
            diff1 = tmp15Result - tmp16;
            num = tmp16;
          }
        } else {
          diff1 = closure_1_9() - tmp16;
          num = tmp16;
        }
      }
    } else if (arg2 < undefined) {
      if (typeof closure_1_18 !== "function") {
        const merged8 = Object.assign();
      }
      const tmp9 = closure_1_12(arg2);
      if (tmp9 > null) {
        const _HermesInternal = HermesInternal;
        const self = this;
        const self2 = this;
        const _default8 = new closure_1_0.default("Failed to execute 'measure' on 'Performance': The mark '" + arg2 + "' does not exist.", "SyntaxError");
        throw _default8;
      } else {
        diff1 = tmp9;
        num = 0;
      }
    } else {
      num = 0;
      diff1 = closure_1_9();
    }
    closure_1_17.name = StringResult;
    closure_1_17.startTime = num;
    closure_1_17.duration = diff1;
    closure_1_17.detail = defaultResult;
    const self17 = this;
    const self18 = this;
    const performanceMeasure = new closure_1_7.PerformanceMeasure(closure_1_17);
    closure_1_11(StringResult, num, diff1, performanceMeasure);
    return performanceMeasure;
  }
}
