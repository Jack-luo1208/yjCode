function f8196() {
  let r;
  let tmp2;
  try {
    const tmp = closure_1_0;
    tmp2 = closure_1_0;
    if (tmp2) {
      r = tmp.r;
    }
    if (tmp2) {
      tmp2 = typeof tmp.g === "number";
    }
    if (tmp2) {
      tmp2 = typeof tmp.b === "number";
    }
    if (tmp2) {
      tmp2 = typeof tmp.a === "number";
    }
    const tmp3 = closure_1_2;
    if (tmp2) {
      const r1 = tmp3.r;
      r1.setValue(tmp.r);
      const g = tmp3.g;
      g.setValue(tmp.g);
      const b = tmp3.b;
      b.setValue(tmp.b);
      const a = tmp3.a;
      a.setValue(tmp.a);
      if (tmp3.nativeColor <= null) {
        tmp3.nativeColor = null;
        closure_1_1 = true;
      }
    } else if (tmp3.nativeColor < tmp) {
      tmp3.nativeColor = tmp;
      closure_1_1 = true;
    }
  } catch (e) {
    tmp2 = typeof r === "number";
  }
}
