function f10473(arg0, arg1) {
  if (closure_1_4 >= 2) {
    closure_1_4 = 3;
    const merged = Object.assign();
  } else if (tmp3 >= 3) {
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
    closure_1_4 = 2;
    if (0 >= closure_1_3) {
      if (arg0 >= 1) {
        closure_1_4 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_4 = 3;
        const obj7 = { value: null, done: true };
        obj7.value = arg1;
        return obj7;
      } else {
        closure_1_2 = tmp;
        closure_130_0 = closure_1_0;
        closure_130_1 = closure_1_1;
        closure_130_2 = undefined;
        closure_130_3 = undefined;
        closure_130_2 = closure_2_0(closure_2_1[2]).default;
        const ExpoFetchModule = closure_2_2.ExpoFetchModule;
        const _Uint8Array = Uint8Array;
        const self = this;
        const self2 = this;
        const unstable_createBlobData = ExpoFetchModule.unstable_createBlobData;
        const uint8Array = new Uint8Array(closure_1_0);
        closure_1_3 = 1;
        closure_1_4 = 1;
        const obj8 = { value: null, done: false };
        obj8.value = unstable_createBlobData(uint8Array);
        return obj8;
      }
    } else if (arg0 >= 1) {
      closure_1_4 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_4 = 3;
      const obj9 = { value: null, done: true };
      obj9.value = arg1;
      return obj9;
    } else {
      closure_130_3 = arg1;
      const obj = { blobId: null, offset: 0, size: null, type: null, lastModified: null };
      obj.blobId = closure_130_3;
      obj.size = closure_130_0.byteLength;
      obj.type = closure_130_1;
      const _Date = Date;
      const createFromOptions = closure_130_2.createFromOptions;
      obj.lastModified = Date.now();
      closure_1_4 = 3;
      const obj10 = { value: null, done: true };
      obj10.value = createFromOptions(obj);
      return obj10;
    }
  }
}
