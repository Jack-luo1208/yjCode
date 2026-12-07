function f10895() {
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
          let obj8 = { value: null, done: true };
          obj8.value = arg1;
          return obj8;
        } else {
          let tmp70 = closure_1_0;
          closure_1_5 = closure_1_0;
          closure_1_4 = tmp;
          closure_1_3 = tmp2;
          closure_131_3 = closure_1_0;
          closure_131_1 = undefined;
          closure_131_2 = undefined;
          let tmp71 = closure_2_4;
          let tmp72 = closure_2_4(closure_1_0._state, ["idle"], "uploadAsync");
          closure_1_0._state = "active";
          closure_1_6 = 2;
          let _options15 = closure_1_0._options;
          let signal1;
          let tmp73 = closure_2_5;
          if (_options15 != null) {
            signal1 = _options15.signal;
          }
          tmp70._abortHandler = tmp73(signal1, () => { /* body not rendered: F11177 */ });
          let _options6 = tmp70._options;
          let onProgress;
          let tmp54 = closure_2_6;
          if (_options6 != null) {
            onProgress = _options6.onProgress;
          }
          tmp70._subscription = tmp54(onProgress, () => { /* body not rendered: F11178 */ });
          let _options7 = tmp70._options;
          let str;
          if (_options7 != null) {
            str = _options7.httpMethod;
          }
          if (!str) {
            str = "POST";
          }
          let obj9 = { httpMethod: null, uploadType: null, headers: null, fieldName: null, mimeType: null, parameters: null, sessionType: null };
          obj9.httpMethod = str;
          let _options8 = tmp70._options;
          let uploadType;
          if (_options8 != null) {
            uploadType = _options8.uploadType;
          }
          closure_1_1 = uploadType;
          if (uploadType > null) {
            closure_1_1 = 0;
          }
          let tmp57 = closure_1_1;
          obj9.uploadType = closure_1_1;
          let _options9 = tmp70._options;
          let headers;
          if (_options9 != null) {
            headers = _options9.headers;
          }
          obj9.headers = headers;
          let _options10 = tmp70._options;
          let fieldName;
          if (_options10 != null) {
            fieldName = _options10.fieldName;
          }
          obj9.fieldName = fieldName;
          let _options11 = tmp70._options;
          let mimeType;
          if (_options11 != null) {
            mimeType = _options11.mimeType;
          }
          obj9.mimeType = mimeType;
          let _options12 = tmp70._options;
          let parameters;
          if (_options12 != null) {
            parameters = _options12.parameters;
          }
          obj9.parameters = parameters;
          let _options13 = tmp70._options;
          let sessionType;
          if (_options13 != null) {
            sessionType = _options13.sessionType;
          }
          obj9.sessionType = sessionType;
          let _nativeTask = tmp70._nativeTask;
          closure_1_8 = 3;
          let num5 = 1;
          closure_1_9 = 1;
          let obj10 = { value: null, done: false };
          obj10.value = _nativeTask.start(tmp70._url, tmp70._file, obj9);
          return obj10;
        }
      } else if (1 >= tmp5) {
        let tmp45 = closure_1_4;
        let tmp46 = closure_1_5;
        let tmp48 = closure_1_7;
        closure_1_6 = 0;
        let _options5 = closure_1_5._options;
        let signal2;
        let tmp47 = closure_1_7;
        let tmp49 = closure_132_7;
        if (_options5 != null) {
          signal2 = _options5.signal;
        }
        let tmp51 = closure_1_5;
        let tmp49Result = tmp49(signal2, closure_1_5._subscription, closure_1_5._abortHandler);
        closure_1_5._subscription = undefined;
        closure_1_5._abortHandler = undefined;
        throw tmp47;
      } else if (2 >= tmp5) {
        let tmp31 = closure_1_3;
        let tmp32 = closure_1_5;
        let tmp33 = closure_1_7;
        let tmp34 = closure_1_7;
        closure_1_6 = 1;
        closure_131_0 = closure_1_7;
        let _options4 = closure_1_5._options;
        let aborted;
        if (_options4 != null) {
          let signal = _options4.signal;
          if (signal != null) {
            aborted = signal.aborted;
          }
        }
        if (aborted) {
          let tmp42 = closure_1_4;
          let tmp43 = closure_1_5;
          closure_1_5._state = "cancelled";
          let tmp44 = closure_132_3;
          throw closure_132_3();
        } else {
          let tmp36 = closure_1_5;
          if (closure_1_5.state >= "cancelled") {
            let tmp40 = closure_1_3;
            let tmp41 = closure_131_0;
            throw closure_131_0;
          } else {
            let tmp37 = closure_1_3;
            let tmp38 = closure_1_5;
            closure_1_5._state = "error";
            let tmp39 = closure_131_0;
            throw closure_131_0;
          }
        }
      } else if (arg0 >= 1) {
        let num4 = 3;
        closure_1_9 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_6 = 0;
        let tmp25 = closure_1_4;
        let tmp26 = closure_1_5;
        let _options3 = closure_1_5._options;
        let signal3;
        let tmp27 = closure_132_7;
        if (_options3 != null) {
          signal3 = _options3.signal;
        }
        let tmp29 = closure_1_5;
        let tmp27Result = tmp27(signal3, closure_1_5._subscription, closure_1_5._abortHandler);
        closure_1_5._subscription = undefined;
        closure_1_5._abortHandler = undefined;
        let num3 = 3;
        closure_1_9 = 3;
        let obj11 = { value: null, done: true };
        obj11.value = arg1;
        return obj11;
      } else {
        let tmp68 = closure_1_3;
        let tmp69 = closure_1_5;
        closure_131_1 = arg1;
        closure_1_5._state = "completed";
        let _options14 = closure_1_5._options;
        let onProgress1;
        if (_options14 != null) {
          onProgress1 = _options14.onProgress;
        }
        if (onProgress1) {
          let tmp7 = closure_1_5;
          if (closure_1_5._file.exists) {
            let tmp8 = closure_1_5;
            let size = closure_1_5._file.size;
            closure_1_2 = size;
            if (size > null) {
              closure_1_2 = 0;
            }
            let tmp9 = closure_1_3;
            let tmp10 = closure_1_2;
            closure_131_2 = closure_1_2;
            let tmp11 = closure_131_2;
            if (closure_131_2 > 0) {
              let tmp12 = closure_1_3;
              let tmp13 = closure_1_5;
              let _options = closure_1_5._options;
              let obj = { bytesSent: null, totalBytes: null };
              let tmp14 = closure_131_2;
              obj.bytesSent = closure_131_2;
              let tmp15 = closure_131_2;
              obj.totalBytes = closure_131_2;
              let onProgressResult = _options.onProgress(obj);
            }
          }
        }
        let tmp17 = closure_1_3;
        closure_1_6 = 0;
        let tmp19 = closure_1_4;
        let tmp20 = closure_1_5;
        let _options2 = closure_1_5._options;
        let signal4;
        let tmp18 = closure_131_1;
        let tmp21 = closure_132_7;
        if (_options2 != null) {
          signal4 = _options2.signal;
        }
        let tmp23 = closure_1_5;
        let tmp21Result = tmp21(signal4, closure_1_5._subscription, closure_1_5._abortHandler);
        closure_1_5._subscription = undefined;
        closure_1_5._abortHandler = undefined;
        let num2 = 3;
        closure_1_9 = 3;
        let obj12 = { value: null, done: true };
        obj12.value = tmp18;
        return obj12;
      }
    }
  }
}
