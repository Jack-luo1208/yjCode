function f10475(arg0) {
  const tmp2 = closure_1_6;
  if (closure_1_6 >= 2) {
    closure_1_6 = 3;
    const merged = Object.assign();
  } else if (tmp2 >= 3) {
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
    closure_1_6 = 2;
    const tmp38 = closure_1_5;
    if (0 >= closure_1_5) {
      if (arg0 >= 1) {
        closure_1_6 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_6 = 3;
        const obj23 = { value: null, done: true };
        obj23.value = arg1;
        return obj23;
      } else {
        closure_1_4 = tmp2;
        const str5 = closure_1_0;
        closure_132_0 = closure_1_0;
        closure_132_1 = undefined;
        closure_132_2 = undefined;
        closure_132_3 = undefined;
        if (closure_1_0 > null) {
          closure_1_6 = 3;
          const obj24 = { value: null, done: true };
          obj24.value = { body: null };
          return obj24;
        } else if (typeof str5 === "string") {
          const _TextEncoder2 = TextEncoder;
          const self11 = this;
          const self12 = this;
          const encoder2 = new TextEncoder();
          const obj25 = { body: null };
          obj25.body = encoder2.encode(str5);
          closure_1_6 = 3;
          const obj26 = { value: null, done: true };
          obj26.value = obj25;
          return obj26;
        } else {
          const _ArrayBuffer2 = ArrayBuffer;
          if (str5 instanceof ArrayBuffer) {
            const obj27 = { body: null };
            const _Uint8Array3 = Uint8Array;
            const self9 = this;
            const self10 = this;
            const uint8Array = new Uint8Array(str5);
            obj27.body = uint8Array;
            closure_1_6 = 3;
            const obj28 = { value: null, done: true };
            obj28.value = obj27;
            return obj28;
          } else {
            const _ArrayBuffer = ArrayBuffer;
            if (ArrayBuffer.isView(str5)) {
              const obj29 = { body: null };
              const _Uint8Array2 = Uint8Array;
              const self7 = this;
              const self8 = this;
              const uint8Array1 = new Uint8Array(str5.buffer, str5.byteOffset, str5.byteLength);
              obj29.body = uint8Array1;
              closure_1_6 = 3;
              const obj30 = { value: null, done: true };
              obj30.value = obj29;
              return obj30;
            } else {
              const _Blob = Blob;
              if (!(str5 instanceof Blob)) {
                if (!closure_2_3(str5)) {
                  const _URLSearchParams = URLSearchParams;
                  if (str5 instanceof URLSearchParams) {
                    const _TextEncoder = TextEncoder;
                    const self5 = this;
                    const self6 = this;
                    const encoder = new TextEncoder();
                    const obj31 = { body: null };
                    obj31.body = encoder.encode(str5.toString());
                    closure_1_6 = 3;
                    const obj32 = { value: null, done: true };
                    obj32.value = obj31;
                    return obj32;
                  } else {
                    const _ReadableStream = ReadableStream;
                    if (str5 instanceof ReadableStream) {
                      closure_1_5 = 2;
                      closure_1_6 = 1;
                      const obj33 = { value: null, done: false };
                      obj33.value = closure_2_2(str5);
                      return obj33;
                    } else {
                      const _FormData = FormData;
                      if (str5 instanceof FormData) {
                        closure_1_5 = 3;
                        closure_1_6 = 1;
                        const obj34 = { value: null, done: false };
                        obj34.value = closure_2_1.convertFormDataAsync(str5);
                        return obj34;
                      } else {
                        const _TypeError = TypeError;
                        const self3 = this;
                        const self4 = this;
                        const typeError = new TypeError("Unsupported BodyInit type");
                        throw typeError;
                      }
                    }
                  }
                }
              }
              closure_1_3 = {};
              const _Uint8Array = Uint8Array;
              closure_1_2 = Uint8Array;
              closure_1_5 = 1;
              closure_1_6 = 1;
              const obj35 = { value: null, done: false };
              obj35.value = closure_2_0.blobToArrayBufferAsync(str5);
              return obj35;
            }
          }
        }
      }
    } else if (1 >= tmp38) {
      if (arg0 >= 1) {
        closure_1_6 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_6 = 3;
        const obj36 = { value: null, done: true };
        obj36.value = arg1;
        return obj36;
      } else {
        const self = this;
        const self2 = this;
        const tmp13 = new closure_1_2(arg1);
        closure_1_3.body = tmp13;
        const type = closure_132_0.type;
        closure_1_1 = type;
        if (type > null) {
          closure_1_1 = "";
        }
        const items = ["Content-Type"];
        items[1] = closure_1_1;
        const items1 = [];
        items1[0] = items;
        closure_1_3.defaultHeaders = items1;
        closure_1_6 = 3;
        const obj37 = { value: null, done: true };
        obj37.value = closure_1_3;
        return obj37;
      }
    } else if (2 >= tmp38) {
      if (arg0 >= 1) {
        closure_1_6 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_6 = 3;
        const obj38 = { value: null, done: true };
        obj38.value = arg1;
        return obj38;
      } else {
        closure_132_1 = arg1;
        const obj39 = { body: null };
        obj39.body = closure_132_1;
        closure_1_6 = 3;
        const obj40 = { value: null, done: true };
        obj40.value = obj39;
        return obj40;
      }
    } else if (arg0 >= 1) {
      closure_1_6 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_6 = 3;
      const obj41 = { value: null, done: true };
      obj41.value = arg1;
      return obj41;
    } else {
      ({ body: closure_132_2, boundary: closure_132_3 } = arg1);
      const obj = { body: null, overriddenHeaders: null };
      obj.body = closure_132_2;
      const _HermesInternal = HermesInternal;
      const items2 = ["Content-Type"];
      items2[1] = "multipart/form-data; boundary=" + closure_132_3;
      const items3 = [];
      items3[0] = items2;
      obj.overriddenHeaders = items3;
      closure_1_6 = 3;
      const obj42 = { value: null, done: true };
      obj42.value = obj;
      return obj42;
    }
  }
}
