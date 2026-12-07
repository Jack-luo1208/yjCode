function f10294(arg0, arg1) {
  if (closure_1_15 >= 2) {
    closure_1_15 = 3;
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
      closure_1_15 = 2;
      let tmp5 = closure_1_14;
      if (0 >= closure_1_14) {
        if (arg0 >= 1) {
          let num10 = 3;
          closure_1_15 = 3;
          throw arg1;
        } else if (arg0 >= 2) {
          let num9 = 3;
          closure_1_15 = 3;
          let obj10 = { value: null, done: true };
          obj10.value = arg1;
          return obj10;
        } else {
          closure_1_11 = tmp;
          closure_1_10 = tmp2;
          let request = closure_1_0;
          let tmp97 = closure_1_1;
          closure_138_0 = undefined;
          closure_138_1 = undefined;
          closure_138_2 = undefined;
          closure_138_3 = undefined;
          closure_138_4 = undefined;
          closure_138_5 = undefined;
          closure_138_6 = undefined;
          closure_138_7 = undefined;
          closure_138_8 = undefined;
          closure_138_9 = undefined;
          closure_138_10 = undefined;
          closure_138_11 = undefined;
          closure_138_12 = undefined;
          let tmp98 = closure_2_4;
          let tmp99 = closure_2_4(closure_1_0);
          let url = closure_1_0;
          if (tmp99) {
            url = request.url;
          }
          closure_138_0 = url;
          let tmp60 = closure_2_5;
          let tmp61 = closure_2_5(tmp97);
          closure_1_2 = tmp61;
          if (tmp61 > null) {
            let tmp60Result = null;
            if (tmp99) {
              tmp60Result = tmp60(request);
            }
            closure_1_2 = tmp60Result;
          }
          let signal;
          let tmp63 = closure_1_2;
          if (tmp97 != null) {
            signal = tmp97.signal;
          }
          closure_1_3 = signal;
          if (signal > null) {
            let signal1;
            if (tmp99) {
              signal1 = request.signal;
            }
            closure_1_3 = signal1;
          }
          let tmp66 = closure_1_3;
          closure_138_1 = closure_1_3;
          let redirect;
          if (tmp97 != null) {
            redirect = tmp97.redirect;
          }
          closure_1_4 = redirect;
          if (redirect > null) {
            let redirect1;
            if (tmp99) {
              redirect1 = request.redirect;
            }
            closure_1_4 = redirect1;
          }
          let tmp69 = closure_1_4;
          closure_138_2 = closure_1_4;
          let method;
          if (tmp97 != null) {
            method = tmp97.method;
          }
          closure_1_5 = method;
          if (method > null) {
            let method1;
            if (tmp99) {
              method1 = request.method;
            }
            closure_1_5 = method1;
          }
          let tmp72 = closure_1_5;
          closure_138_3 = closure_1_5;
          let credentials;
          if (tmp97 != null) {
            credentials = tmp97.credentials;
          }
          closure_1_6 = credentials;
          if (credentials > null) {
            let credentials1;
            if (tmp99) {
              credentials1 = request.credentials;
            }
            closure_1_6 = credentials1;
          }
          let tmp75 = closure_1_6;
          closure_138_4 = closure_1_6;
          if (closure_1_6 >= "same-origin") {
            closure_138_4 = "include";
          }
          let tmp76 = closure_2_3;
          let headers;
          let normalizeHeadersInit = closure_2_3.normalizeHeadersInit;
          if (tmp97 != null) {
            headers = tmp97.headers;
          }
          closure_1_7 = headers;
          if (headers > null) {
            let headers1;
            if (tmp99) {
              headers1 = request.headers;
            }
            closure_1_7 = headers1;
          }
          let tmp79 = closure_1_7;
          closure_138_5 = normalizeHeadersInit(closure_1_7);
          closure_138_6 = null;
          let tmp80 = closure_2_2;
          let self5 = this;
          let self6 = this;
          let fetchResponse = new closure_2_2.FetchResponse(() => { /* body not rendered: F11090 */ });
          let tmp82 = fetchResponse;
          closure_138_7 = fetchResponse;
          let tmp83 = closure_2_0;
          let self7 = this;
          let self8 = this;
          let tmp84 = fetchResponse;
          let nativeRequest = new closure_2_0.ExpoFetchModule.NativeRequest(fetchResponse);
          let tmp86 = nativeRequest;
          closure_138_8 = nativeRequest;
          let tmp87 = closure_2_3;
          closure_1_14 = 1;
          let num8 = 1;
          closure_1_15 = 1;
          let obj11 = { value: null, done: false };
          obj11.value = closure_2_3.normalizeBodyInitAsync(tmp63);
          return obj11;
        }
      } else if (1 >= tmp5) {
        if (arg0 >= 1) {
          let num7 = 3;
          closure_1_15 = 3;
          throw arg1;
        } else if (arg0 >= 2) {
          let num6 = 3;
          closure_1_15 = 3;
          let obj12 = { value: null, done: true };
          obj12.value = arg1;
          return obj12;
        } else {
          let tmp94 = closure_1_10;
          ({ body: closure_138_9, defaultHeaders: closure_138_10, overriddenHeaders: closure_138_11 } = arg1);
          let tmp95 = closure_138_10;
          let tmp96 = closure_1_10;
          if (closure_138_10) {
            let tmp24 = closure_1_11;
            let tmp25 = closure_139_3;
            let tmp26 = closure_138_10;
            let tmp27 = closure_138_5;
            closure_138_5 = closure_139_3.overrideHeaders(closure_138_10, closure_138_5);
          } else {
            let tmp19 = closure_138_11;
            if (tmp19) {
              let tmp20 = closure_1_11;
              let tmp21 = closure_139_3;
              let tmp22 = closure_138_5;
              let tmp23 = closure_138_11;
              closure_138_5 = closure_139_3.overrideHeaders(closure_138_5, closure_138_11);
            }
          }
          let tmp28 = closure_1_10;
          let tmp29 = closure_138_4;
          closure_1_8 = closure_138_4;
          if (closure_138_4 > null) {
            closure_1_8 = "include";
          }
          let obj13 = { credentials: null, headers: null, method: null, redirect: null };
          let tmp30 = closure_1_10;
          let tmp31 = closure_1_8;
          obj13.credentials = closure_1_8;
          let tmp32 = closure_138_5;
          obj13.headers = closure_138_5;
          let tmp33 = closure_138_3;
          let str = "GET";
          if (closure_138_3 != null) {
            let tmp34 = closure_1_10;
            let tmp35 = closure_1_11;
            let tmp36 = closure_139_3;
            let tmp37 = closure_138_3;
            str = closure_139_3.normalizeMethod(closure_138_3);
          }
          let tmp38 = closure_1_10;
          obj13.method = str;
          let tmp39 = closure_138_2;
          closure_1_9 = closure_138_2;
          if (closure_138_2 > null) {
            closure_1_9 = "follow";
          }
          let tmp40 = closure_1_10;
          let tmp41 = closure_1_9;
          obj13.redirect = closure_1_9;
          closure_138_12 = obj13;
          let tmp42 = closure_138_1;
          if (tmp42) {
            let tmp43 = closure_138_1;
            if (closure_138_1.aborted) {
              let tmp53 = closure_1_10;
              let tmp54 = closure_1_11;
              let tmp55 = closure_139_1;
              let obj14 = { cause: null };
              let tmp56 = closure_138_1;
              obj14.cause = closure_138_1.reason;
              let self3 = this;
              let self4 = this;
              let str2 = "The operation was aborted.";
              let tmp57 = obj14;
              let fetchError = new closure_139_1.FetchError("The operation was aborted.", obj14);
              let tmp59 = fetchError;
              throw fetchError;
            }
          }
          let tmp44 = closure_1_10;
          let tmp45 = closure_1_11;
          let tmp46 = closure_139_6;
          let tmp47 = closure_138_1;
          closure_138_6 = closure_139_6(closure_138_1, () => { /* body not rendered: F11091 */ });
          let tmp48 = closure_1_10;
          closure_1_13 = 1;
          let tmp49 = closure_138_8;
          let tmp50 = closure_138_0;
          let _HermesInternal = HermesInternal;
          let tmp51 = closure_138_12;
          let tmp52 = closure_138_9;
          closure_1_14 = 3;
          let num5 = 1;
          closure_1_15 = 1;
          let obj15 = { value: null, done: false };
          obj15.value = closure_138_8.start("" + closure_138_0, closure_138_12, closure_138_9);
          return obj15;
        }
      } else if (2 >= tmp5) {
        let tmp8 = closure_1_10;
        let tmp9 = closure_1_12;
        let tmp10 = closure_1_12;
        closure_1_13 = 0;
        closure_138_13 = closure_1_12;
        let tmp11 = closure_138_13;
        let _Error = Error;
        let tmp12 = closure_1_10;
        let tmp13 = closure_1_11;
        let tmp14 = closure_139_1;
        let FetchError = closure_139_1.FetchError;
        if (closure_138_13 instanceof Error) {
          let tmp18 = closure_138_13;
          throw FetchError.createFromError(closure_138_13);
        } else {
          let _String = String;
          let tmp15 = closure_138_13;
          let self = this;
          let self2 = this;
          let fetchError1 = new FetchError(String(closure_138_13));
          let tmp17 = fetchError1;
          throw fetchError1;
        }
      } else if (arg0 >= 1) {
        let num4 = 3;
        closure_1_15 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_13 = 0;
        let num3 = 3;
        closure_1_15 = 3;
        let obj16 = { value: null, done: true };
        obj16.value = arg1;
        return obj16;
      } else {
        closure_1_13 = 0;
        let tmp6 = closure_1_10;
        let tmp7 = closure_138_7;
        let num2 = 3;
        closure_1_15 = 3;
        let obj = { value: null, done: true };
        obj.value = closure_138_7;
        return obj;
      }
    }
  }
}
