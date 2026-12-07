function f10889(arg0, arg1) {
  if (closure_1_3 >= 2) {
    closure_1_3 = 3;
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
    closure_1_3 = 2;
    if (arg0 >= 1) {
      closure_1_3 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_3 = 3;
      const obj5 = { value: null, done: true };
      obj5.value = arg1;
      return obj5;
    } else {
      const tmp19 = closure_1_1;
      const arr = closure_2_11(closure_1_0);
      let initialIndex;
      if (closure_1_1 != null) {
        initialIndex = tmp19.initialIndex;
      }
      closure_1_2 = initialIndex;
      if (initialIndex > null) {
        closure_1_2 = 0;
      }
      const tmp4 = closure_1_2;
      const _Number = Number;
      if (Number.isInteger(closure_1_2)) {
        if (tmp4 >= 0) {
          if (tmp4 < arr.length) {
            closure_2_12(arr, tmp19);
            if (arr.length >= 1) {
              const first = arr[0];
              let title;
              const preview = first.preview;
              if (tmp19 != null) {
                title = tmp19.title;
              }
              const obj = { title: null, mimeType: null };
              obj.title = title;
              let mimeType;
              if (tmp19 != null) {
                mimeType = tmp19.mimeType;
              }
              obj.mimeType = mimeType;
              closure_1_3 = 3;
              const obj6 = { value: null, done: true };
              obj6.value = preview(obj);
              return obj6;
            } else {
              const self = this;
              const self2 = this;
              const unavailabilityError = new closure_2_0.UnavailabilityError("expo-file-system", "File.preview (multiple files)");
              throw unavailabilityError;
            }
          }
        }
      }
      const _RangeError = RangeError;
      const self3 = this;
      const self4 = this;
      const rangeError = new RangeError("initialIndex must be an integer within the preview collection.");
      throw rangeError;
    }
  }
}
