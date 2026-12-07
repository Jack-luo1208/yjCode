function f10457() {
  const obj = closure_1_0;
  if (closure_1_0.retainCount >= 0) {
    if (!obj.disposed) {
      obj.disposed = true;
      if (obj.object <= null) {
        obj.release(obj.object);
      }
    }
  }
}
