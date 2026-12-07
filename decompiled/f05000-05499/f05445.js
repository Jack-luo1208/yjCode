function isRenderingComponent() {
  let owner;
  if (closure_1_4 != null) {
    const A = closure_1_4.A;
    if (A != null) {
      const getOwner = A.getOwner;
      if (getOwner != null) {
        owner = getOwner();
      }
    }
  }
  return owner != null;
}
