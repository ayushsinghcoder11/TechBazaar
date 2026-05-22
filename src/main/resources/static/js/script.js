document.addEventListener("DOMContentLoaded", () => {
  const scroller = document.querySelector(".brands-scroll");
  const dots = document.querySelectorAll(".brand-dots .dot");
  if (!scroller) return;

  scroller.addEventListener("scroll", () => {
    const index = Math.round(scroller.scrollLeft / scroller.clientWidth);
    dots.forEach(d => d.classList.remove("active"));
    if (dots[index]) dots[index].classList.add("active");
  });
});
