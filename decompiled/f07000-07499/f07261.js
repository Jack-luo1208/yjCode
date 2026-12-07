function useTheme() {
  const context = closure_1_0.useContext(closure_1_7);
  if (context) {
    return context.theme;
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("useApp must be used inside AppProvider");
    throw error;
  }
}
