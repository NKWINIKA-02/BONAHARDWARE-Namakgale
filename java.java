
  <link rel="stylesheet" href="css.css">
const Cart = (() => {
  let items = []; 
  function add(name, price) {
    const found = items.find(i => i.name === name);
    if (found) { found.qty += 1; }
    else { items.push({ name, price, qty: 1 }); }
    render();
  }

  function remove(index) {
    items.splice(index, 1);
    render();
  }

  function setQty(index, qty) {
    const q = Math.max(1, parseInt(qty || 1, 10));

    items[index].qty = q;
    render();
  }

  function total() {
    return items.reduce((sum, i) => sum + i.price * i.qty, 0);
  }

  function render() {
    const list = document.querySelector('#cart-items');
    const totalEl = document.querySelector('#cart-total');
    const countEl = document.querySelector('#cart-count');
    if (!list || !totalEl) return;

    list.innerHTML = '';
    items.forEach((i, idx) => {
      const row = 

document.createElement('div');
      row.className = 'line';
      row.innerHTML = `
        <div>
          <div><strong>${i.name}</strong></div>
          <div class="small">R${i.price.toFixed(2)}</div>
        </div>
        <div class="qty">
          <input type="number" min="1" value="${i.qty}" style="width:64px" onchange="Cart.setQty(${idx}, this.value)">
          <div><strong>R${(i.price * i.qty).toFixed(2)}</strong></div>
          <button class="remove" onclick="Cart.remove(${idx})">X</button>
        </div>
      `;
      list.appendChild(row);
    });


    totalEl.textContent = 'R' + total().toFixed(2);
    if (countEl) countEl.textContent = items.reduce((c, i) => c + i.qty, 0);
  }

  function checkout() {
    if (!items.length) { alert('Your cart is empty.'); return; }
    alert('Order placed! Total: R' + total().toFixed(2));
    items = [];
    render();
  }

  return { add, remove, setQty, render, checkout };
})();



===== */
(function setActiveNav(){
  const path = location.pathname.split('/').pop();
  document.querySelectorAll('.navbar a').forEach(a=>{
    const href = a.getAttribute('href');
    if (href && href.endsWith(path)) a.classList.add('active');
  });
})();
