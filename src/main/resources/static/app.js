const chat=document.querySelector('#chat'),input=document.querySelector('#message');
function add(text,user=false){const div=document.createElement('div');div.className='msg'+(user?' user':'');div.textContent=text;chat.append(div);}
function reply(q){q=q.toLowerCase();if(q.includes('refund'))return 'Refunds go to the original payment method after approval.';if(q.includes('order')||q.includes('delivery'))return 'Please share your order ID to check delivery status.';if(q.includes('complaint'))return 'I can create a ticket. Please describe the issue.';if(q.includes('human'))return 'I will escalate this to a human support executive.';return 'I can help with orders, delivery, refunds, products, and complaints.';}
document.querySelector('#send').onclick=()=>{if(!input.value.trim())return;add(input.value,true);add(reply(input.value));input.value='';};
add('Hello! How can I help you today?');
