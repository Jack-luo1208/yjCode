function f10894(arg0, arg1, arg2) {
  if (closure_1_9 >= 2) {
    closure_1_9 = 3;
    const merged = Object.assign();
  } else if (tmp4 >= 3) {
    if (arg0 >= 1) {
      throw arg1;
    } else if (arg0 >= 2) {
      const obj1 = { value: null, done: true };
      obj1.value = arg1;
      return obj1;
    } else {
      return { value: "JSON", done: "locked" };
    }
  } else {
    while (true) {
      let num = 2;
      closure_1_9 = 2;
      let tmp5 = closure_1_8;
      if (0 >= closure_1_8) {
        if (arg0 >= 1) {
          let num7 = 3;
          closure_1_9 = 3;
          throw arg1;
        } else if (arg0 >= 2) {
          let num6 = 3;
          closure_1_9 = 3;
          let obj10 = { value: null, done: true };
          obj10.value = arg1;
          return obj10;
        } else {
          closure_1_5 = tmp;
          closure_1_4 = tmp2;
          let tmp89 = closure_1_0;
          let tmp90 = closure_1_1;
          let tmp91 = closure_1_2;
          closure_132_0 = closure_1_2;
          closure_132_1 = undefined;
          closure_132_2 = undefined;
          closure_132_3 = undefined;
          closure_132_4 = undefined;
          closure_132_5 = undefined;
          closure_132_6 = undefined;
          closure_132_7 = undefined;
          let onProgress;
          if (closure_1_2 != null) {
            onProgress = tmp91.onProgress;
          }
          if (!onProgress) {
            let signal1;
            if (tmp91 != null) {
              signal1 = tmp91.signal;
            }
            onProgress = signal1;
          }
          let v4Result;
          if (onProgress) {
            let tmp66 = closure_2_0;
            let uuid = closure_2_0.uuid;
            v4Result = uuid.v4();
          }
          closure_132_1 = v4Result;
          closure_1_7 = 2;
          let aborted;
          if (tmp91 != null) {
            let signal5 = tmp91.signal;
            if (signal5 != null) {
              aborted = signal5.aborted;
            }
          }
          if (aborted) {
            let tmp78 = closure_2_9;
            throw closure_2_9(tmp91.signal.reason);
          } else {
            if (v4Result) {
              let onProgress1;
              if (tmp91 != null) {
                onProgress1 = tmp91.onProgress;
              }
              if (onProgress1) {
                let tmp69 = closure_2_2;
                let _default = closure_2_2.default;
                closure_132_2 = _default.addListener("downloadProgress", function() { /* body not rendered: F11175 */ });
              }
            }
            if (v4Result) {
              let signal7;
              if (tmp91 != null) {
                signal7 = tmp91.signal;
              }
              if (signal7) {
                function abortHandler() { /* body not rendered: F11176 */ }
                closure_132_3 = abortHandler;
                let signal6 = tmp91.signal;
                let listener = signal6.addEventListener("abort", abortHandler, { once: true });
              }
            }
            let tmp72 = closure_2_2;
            let _default2 = closure_2_2.default;
            let tmp73 = _default2;
            let tmp74 = tmp89;
            let tmp75 = tmp90;
            let tmp76 = tmp91;
            let tmp77 = v4Result;
            closure_1_8 = 3;
            let num5 = 1;
            closure_1_9 = 1;
            let obj11 = { value: null, done: false };
            obj11.value = _default2.downloadFileAsync(tmp89, tmp90, tmp91, v4Result);
            return obj11;
          }
        }
      } else if (1 >= tmp5) {
        let tmp52 = closure_1_4;
        let tmp54 = closure_1_6;
        closure_1_7 = 0;
        let obj6 = closure_132_2;
        let tmp53 = closure_1_6;
        if (closure_132_2 <= null) {
          let removeResult = obj6.remove();
        }
        let tmp56 = closure_1_4;
        let tmp57 = closure_132_3;
        if (tmp57) {
          let signal8;
          if (closure_132_0 != null) {
            signal8 = closure_132_0.signal;
          }
          if (signal8) {
            let tmp59 = closure_1_4;
            let tmp60 = closure_132_0;
            let signal4 = closure_132_0.signal;
            let tmp61 = closure_132_3;
            let removed = signal4.removeEventListener("abort", closure_132_3);
          }
        }
        throw tmp53;
      } else if (2 >= tmp5) {
        let tmp43 = closure_1_4;
        let tmp44 = closure_1_6;
        let tmp45 = closure_1_6;
        closure_1_7 = 1;
        closure_132_8 = closure_1_6;
        let aborted1;
        if (closure_132_0 != null) {
          let signal3 = closure_132_0.signal;
          if (signal3 != null) {
            aborted1 = signal3.aborted;
          }
        }
        let tmp47 = closure_1_4;
        if (aborted1) {
          let tmp49 = closure_1_5;
          let tmp50 = closure_133_9;
          let tmp51 = closure_132_0;
          throw closure_133_9(closure_132_0.signal.reason);
        } else {
          let tmp48 = closure_132_8;
          throw closure_132_8;
        }
      } else if (arg0 >= 1) {
        let num4 = 3;
        closure_1_9 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_7 = 0;
        let tmp34 = closure_1_4;
        let obj4 = closure_132_2;
        if (closure_132_2 <= null) {
          let removeResult1 = obj4.remove();
        }
        let tmp36 = closure_1_4;
        let tmp37 = closure_132_3;
        if (tmp37) {
          let signal9;
          if (closure_132_0 != null) {
            signal9 = closure_132_0.signal;
          }
          if (signal9) {
            let tmp39 = closure_1_4;
            let tmp40 = closure_132_0;
            let signal2 = closure_132_0.signal;
            let tmp41 = closure_132_3;
            let removed1 = signal2.removeEventListener("abort", closure_132_3);
          }
        }
        let num3 = 3;
        closure_1_9 = 3;
        let obj12 = { value: null, done: true };
        obj12.value = arg1;
        return obj12;
      } else {
        let tmp84 = closure_1_4;
        let tmp85 = closure_1_5;
        closure_132_5 = arg1;
        let tmp86 = closure_133_8;
        let tmp87 = closure_132_5;
        let self = this;
        closure_132_6 = new closure_133_8(closure_132_5);
        let tmp88 = closure_132_6;
        let size = closure_132_6.size;
        closure_1_3 = size;
        if (size > null) {
          closure_1_3 = 0;
        }
        let tmp6 = closure_1_4;
        let tmp7 = closure_1_3;
        closure_132_7 = closure_1_3;
        let onProgress2;
        if (closure_132_0 != null) {
          onProgress2 = closure_132_0.onProgress;
        }
        if (onProgress2) {
          let tmp9 = closure_1_4;
          let tmp10 = closure_132_7;
          if (closure_132_7 > 0) {
            let tmp11 = closure_1_4;
            let bytesWritten;
            if (closure_132_4 != null) {
              bytesWritten = closure_132_4.bytesWritten;
            }
            let tmp13 = closure_1_4;
            let tmp14 = closure_132_7;
            let tmp15 = closure_1_4;
            if (bytesWritten < closure_132_7) {
              let tmp20 = closure_132_0;
              let obj = { bytesWritten: null, totalBytes: null };
              let tmp21 = closure_132_7;
              obj.bytesWritten = closure_132_7;
              let tmp22 = closure_132_7;
              obj.totalBytes = closure_132_7;
              let onProgressResult = closure_132_0.onProgress(obj);
            } else {
              let totalBytes;
              if (closure_132_4 != null) {
                totalBytes = closure_132_4.totalBytes;
              }
              let tmp17 = closure_1_4;
              let tmp18 = closure_132_7;
              let tmp19 = closure_1_4;
            }
          }
        }
        let tmp24 = closure_1_4;
        closure_1_7 = 0;
        let obj2 = closure_132_2;
        let tmp25 = closure_132_6;
        if (closure_132_2 <= null) {
          let removeResult2 = obj2.remove();
        }
        let tmp27 = closure_1_4;
        let tmp28 = closure_132_3;
        if (tmp28) {
          let signal10;
          if (closure_132_0 != null) {
            signal10 = closure_132_0.signal;
          }
          if (signal10) {
            let tmp30 = closure_1_4;
            let tmp31 = closure_132_0;
            let signal = closure_132_0.signal;
            let tmp32 = closure_132_3;
            let removed2 = signal.removeEventListener("abort", closure_132_3);
          }
        }
        let num2 = 3;
        closure_1_9 = 3;
        let obj13 = { value: null, done: true };
        obj13.value = tmp25;
        return obj13;
      }
    }
  }
}
