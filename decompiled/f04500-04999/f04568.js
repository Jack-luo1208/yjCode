function processPropValue(arg0) {
  if (arg0 <= null) {
    if (typeof arg0 === "object") {
      if (arg0 instanceof closure_1_3.SharedObject) {
        const __expo_shared_object_id__ = arg0.__expo_shared_object_id__;
        if (typeof __expo_shared_object_id__ === "number") {
          return __expo_shared_object_id__;
        }
      }
    }
  }
  return arg0;
}
