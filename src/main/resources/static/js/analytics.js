function viewTranscript(callId) {

    window.location.href =
        `call-details.html?id=${callId}`;
}

$(document).ready(async function () {

	function formatDate(dateString) {

	    if (!dateString) {
	        return "";
	    }

	    const date = new Date(dateString);

	    return date.toLocaleString();
	}
	
    const response = await fetch(
        "http://localhost:8080/api/analytics",
        {
            headers: authHeaders()
        });

    const data = await response.json();

    $("#totalCalls").text(
        "Total Calls: " + data.totalCalls);

    $("#avgDuration").text(
        "Average Duration: " +
        Math.round(data.averageCallDuration) +
        " seconds");

    $("#greetingRate").text(
        "Greeting Rate: " +
        data.greetingRate.toFixed(1) +
        "%");

    $("#topIntent").text(
        "Top Intent: " +
        data.topIntent);
		
		const intentResponse =
		    await fetch(
		        "http://localhost:8080/api/intent-breakdown",
		        {
		            headers: authHeaders()
		        });

		const intentData =
		    await intentResponse.json();

		const labels =
		    intentData.map(x => x.intent);

		const values =
		    intentData.map(x => x.count);

		new Chart(
		    document.getElementById("intentPieChart"),
		    {
		        type: "pie",

		        data: {
		            labels: labels,

		            datasets: [{
		                data: values
		            }]
		        },
				
				
				options: {
				    responsive: true,
				    maintainAspectRatio: false,
				
				plugins: {
				               legend: {
				                   labels: {
				                       color: "white",
									   font: {
									       size: 18
									   }
				                   }
				               },
				               title: {
				                   display: true,
				                   text: "Calls by Intent",
				                   color: "white",
								   font: {
								       size: 24,
								       weight: "bold"
								   }
				           }
				      }
				 }
		    }
		);
		
		const dailyResponse =
		    await fetch(
		        "http://localhost:8080/api/calls-per-day",
		        {
		            headers: authHeaders()
		        });

		const dailyData =
		    await dailyResponse.json();

		const dates =
		    dailyData.map(x => x.date);

		const counts =
		    dailyData.map(x => x.count);
			
			new Chart(
			    document.getElementById("callsPerDayChart"),
			    {
			        type: "line",

			        data: {

			            labels: dates,

			            datasets: [{

			                label: "Calls",

			                data: counts,

			                fill: false,

			                tension: 0.3
			            }]
			        },

			        options: {

			            responsive: true,

			            maintainAspectRatio: false,

			            plugins: {

			                title: {

			                    display: true,

			                    text: "Calls Per Day",

			                    color: "white",

			                    font: {

			                        size: 24,

			                        weight: "bold"
			                    }
			                },

			                legend: {

			                    labels: {

			                        color: "white",

			                        font: {

			                            size: 18
			                        }
			                    }
			                }
			            },

			            scales: {

			                x: {

			                    ticks: {

			                        color: "white"
			                    },

			                    grid: {

			                        color: "#444"
			                    }
			                },

			                y: {

			                    beginAtZero: true,

			                    ticks: {

			                        color: "white",

			                        stepSize: 1
			                    },

			                    grid: {

			                        color: "#444"
			                    }
			                }
			            }
			        }
			    });
				
				const durationResponse =
				    await fetch(
				        "http://localhost:8080/api/duration-by-intent",
				        {
				            headers: authHeaders()
				        });

				const durationData =
				    await durationResponse.json();

				const intents =
				    durationData.map(x => x.intent);

				const durations =
				    durationData.map(x => x.averageDuration);
					
					const colors = [
					    "#4CAF50",
					    "#2196F3",
					    "#FF9800",
					    "#E91E63",
					    "#9C27B0",
					    "#00BCD4",
					    "#FFC107",
					    "#8BC34A"
					];
					
					new Chart(
					    document.getElementById("durationChart"),
					    {
					        type: "bar",

					        data: {

					            labels: intents,

					            datasets: [{

					                label: "Average Duration (seconds)",

					                data: durations,
									
									backgroundColor: colors.slice(0, intents.length)
					            }]
					        },

					        options: {

					            responsive: true,

					            maintainAspectRatio: false,

					            plugins: {

					                title: {

					                    display: true,

					                    text: "Average Call Duration by Intent",

					                    color: "white",

					                    font: {

					                        size: 22,

					                        weight: "bold"
					                    }
					                },

					                legend: {

					                    labels: {

					                        color: "white"
					                    }
					                }
					            },

					            scales: {

					                x: {

					                    ticks: {

					                        color: "white"
					                    },

					                    grid: {

					                        color: "#444"
					                    }
					                },

					                y: {

					                    beginAtZero: true,

					                    title: {

					                        display: true,

					                        text: "Seconds",

					                        color: "white"
					                    },

					                    ticks: {

					                        color: "white"
					                    },

					                    grid: {

					                        color: "#444"
					                    }
					                }
					            }
					        }
					    });
		
		const callsResponse =
		    await fetch(
		        "http://localhost:8080/api/calls",
		        {
		            headers: authHeaders()
		        });

		const calls =
		    await callsResponse.json();
			
			const tbody =
			    $("#callsTable tbody");

			calls.forEach(call => {

			    tbody.append(`
			        <tr>
			            <td>${call.id}</td>
						<td>${call.tenantId}</td>
			            <td>${call.status}</td>
			            <td>${formatDate(call.startedAt)}</td>
			            <td>${formatDate(call.endedAt)}</td>
						<td>
						    <button
						        class="view-btn"
						        onclick="viewTranscript(${call.id})">
						        📄 View Transcript
						    </button>
						</td>
			        </tr>
			    `);
			});
});