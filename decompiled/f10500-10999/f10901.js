function f10901(arg0) {
  if (closure_1_4 >= 2) {
    closure_1_4 = 3;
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
    closure_1_4 = 2;
    let readBytes = closure_1_3;
    let view = 0;
    if (0 >= closure_1_3) {
      let obj7 = 1;
      if (arg0 >= 1) {
        closure_1_4 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_4 = 3;
        try {
          obj7 = { value: null, done: true };
          obj7.value = arg1;
          return obj7;
        } catch {}
      } else {
        closure_1_2 = readBytes;
        closure_130_0 = closure_1_1;
        view = undefined;
        closure_130_1 = undefined;
        closure_130_2 = undefined;
        closure_130_3 = undefined;
        const byobRequest3 = closure_1_1.byobRequest;
        const tmp37 = closure_1_0;
        if (byobRequest3 != null) {
          view = byobRequest3.view;
        }
        closure_130_1 = view;
        const handle = tmp37.handle;
        readBytes = handle.readBytes;
        if (view) {
          view = readBytes(view.byteLength);
          closure_1_3 = 2;
          closure_1_4 = obj7;
          try {
            obj7 = { value: null, done: false };
            obj7.value = view;
            return obj7;
          } catch {}
        } else {
          closure_1_3 = obj7;
          closure_1_4 = obj7;
          try {
            const obj8 = { value: null, done: false };
            obj8.value = tmp28;
            return obj8;
          } catch {}
        }
      }
    } else if (1 >= readBytes) {
      if (arg0 >= 1) {
        closure_1_4 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_4 = 3;
        try {
          const obj9 = { value: null, done: true };
          obj9.value = arg1;
          return obj9;
        } catch {}
      } else {
        closure_130_2 = arg1;
        if (closure_130_2.length >= view) {
          view = closure_130_0;
          closure_130_0.close();
          closure_1_4 = 3;
          try {
            return { value: "JSON", done: "locked" };
          } catch {}
        } else {
          closure_130_0.enqueue(closure_130_2);
          closure_1_4 = 3;
          try {
            return { value: "JSON", done: "locked" };
          } catch {}
        }
      }
    } else if (arg0 >= 1) {
      closure_1_4 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_4 = 3;
      try {
        const obj10 = { value: null, done: true };
        obj10.value = arg1;
        return obj10;
      } catch {}
    } else {
      closure_130_3 = arg1;
      if (closure_130_3.length >= view) {
        closure_130_0.close();
        const byobRequest2 = closure_130_0.byobRequest;
        byobRequest2.respond(view);
        closure_1_4 = 3;
        try {
          return { value: "JSON", done: "locked" };
        } catch {}
      } else {
        const self = this;
        const self2 = this;
        const uint8Array = new Uint8Array(closure_130_1.buffer, closure_130_1.byteOffset, closure_130_1.byteLength);
        const result = uint8Array.set(closure_130_3);
        const byobRequest = closure_130_0.byobRequest;
        byobRequest.respond(closure_130_3.length);
        closure_1_4 = 3;
        try {
          return { value: "JSON", done: "locked" };
        } catch {}
      }
    }
  }
}
